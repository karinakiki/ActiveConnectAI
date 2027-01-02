import { useLocalSearchParams } from 'expo-router';
import { useState } from 'react';
import { FlatList, KeyboardAvoidingView, StyleSheet, Text, TextInput, View } from 'react-native';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { Button } from '@/components/Button';
import { useChat } from '@/features/chat/useChat';
import { useCurrentUser } from '@/features/users/useCurrentUser';
import { colors, radius, spacing, typography } from '@/theme';
import { useHeaderHeight } from 'expo-router/react-navigation';

export default function ConversationScreen() {
  const headerHeight = useHeaderHeight();

  const { email } = useLocalSearchParams<{ email: string }>();
  const { top } = useSafeAreaInsets();
  const { data: currentUser } = useCurrentUser();
  const { messages, isConnected, sendMessage } = useChat(email);
  const [newMessage, setNewMessage] = useState('');

  const handleSendMessage = () => {
    if (newMessage.trim() !== '') {
      sendMessage(newMessage);
      setNewMessage('');
    }
  };

  if (!currentUser) {
    return (
      <View style={styles.container}>
        <Text style={styles.messageText}>Loading user data...</Text>
      </View>
    );
  }

  return (
    <KeyboardAvoidingView
      style={styles.container}
      behavior="padding"
      keyboardVerticalOffset={headerHeight}
    >
      <FlatList
        data={messages}
        contentContainerStyle={styles.list}
        keyExtractor={(item, index) => `${item.sender}-${index}`}
        renderItem={({ item }) => {
          const isMyMessage = item.sender === currentUser.email;
          return (
            <View
              style={[
                styles.message,
                isMyMessage ? styles.myMessage : styles.otherMessage,
              ]}
            >
              <Text style={styles.messageText}>{item.content}</Text>
            </View>
          );
        }}
      />
      <View style={styles.inputRow}>
        <TextInput
          style={styles.input}
          value={newMessage}
          onChangeText={setNewMessage}
          placeholder="Type a message..."
          placeholderTextColor={colors.textMuted}
        />
        <Button title="Send" onPress={handleSendMessage} disabled={!isConnected} />
      </View>
      </KeyboardAvoidingView>
    
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background,
  },
  list: {
    gap: spacing.sm,
    padding: spacing.md,
  },
  message: {
    maxWidth: '80%',
    paddingHorizontal: spacing.md,
    paddingVertical: spacing.sm,
    borderWidth: 1,
    borderRadius: radius.lg,
  },
  myMessage: {
    alignSelf: 'flex-end',
    backgroundColor: colors.primary,
    borderColor: colors.primary,
  },

  otherMessage: {
    alignSelf: 'flex-start',
    backgroundColor: colors.card,
    borderColor: colors.border,
  },
  messageText: {
    ...typography.body,
    color: colors.text,
  },

  inputRow: {
    flexDirection: 'row',
    gap: spacing.sm,
    padding: spacing.md,
  },
  input: {
    flex: 1,
    height: 48,
    paddingHorizontal: spacing.md,
    backgroundColor: colors.card,
    borderWidth: 1,
    borderColor: colors.border,
    borderRadius: radius.md,
    fontSize: typography.body.fontSize,
    color: colors.text,
  },
});
