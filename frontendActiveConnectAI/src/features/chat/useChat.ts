import type { Client } from '@stomp/stompjs';
import { useEffect, useRef, useState } from 'react';
import { createChatClient, type ChatMessage } from './ChatClient';

export const useChat = (partenerEmail: string) => {
  const [messages, setMessages] = useState<ChatMessage[]>([]);
  const [isConnected, setIsConnected] = useState(false);
  const chatClientRef = useRef<Client | null>(null);

  useEffect(() => {
    const chatClient = createChatClient((message) => {
      const isThisChat =
        message.sender === partenerEmail || message.targetId === partenerEmail;

      if (isThisChat) {
        setMessages((prevMessages) => [...prevMessages, message]);
      }
    }, setIsConnected);

    chatClientRef.current = chatClient;
    chatClient.activate();

    return () => {
      chatClient.deactivate();
    };
  }, [partenerEmail]);

  const sendMessage = (content: string) => {
    chatClientRef.current?.publish({
      destination: '/app/chat.sendMessage',
      headers: { 'content-type': 'application/json' },
      body: JSON.stringify({
        content,
        target: 'PRIVATE',
        targetId: partenerEmail,
      }),
    });
  };

  return { messages, isConnected, sendMessage };
};
