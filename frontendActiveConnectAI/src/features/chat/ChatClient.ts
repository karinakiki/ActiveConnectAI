import { Client } from '@stomp/stompjs';
import { tokenStorage } from '@/features/auth/tokenStorage';
import{userApi}from'@/features/users/userApi';
export type ChatMessage = {
  content: string;
  sender: string;
  targetId: string;
  sendTo: 'PRIVATE' | 'GROUP';
  type: 'CHAT' | 'JOIN' | 'LEAVE';
  sentAt: string;
};

const SOCKET_URL = `${process.env.EXPO_PUBLIC_API_URL?.replace('http', 'ws')}/ws`;

export const createChatClient = (
  onMessage: (message: ChatMessage) => void,
  onConnectionChange: (isConnected: boolean) => void,
) => {
  const client = new Client({
    brokerURL: SOCKET_URL,
    reconnectDelay: 5000,
    forceBinaryWSFrames: true,
    appendMissingNULLonIncoming: true,
    beforeConnect: async () => {
     try{ await  userApi.getProfile();

     }catch{
     }

      const { accessToken } = await tokenStorage.get();
      if (accessToken) {
        client.connectHeaders = { Authorization: `Bearer ${accessToken}` };
      }
    },
    onConnect: () => {
      onConnectionChange(true);
      client.subscribe('/user/queue/messages', (frame) => {
        const message: ChatMessage = JSON.parse(frame.body);
        onMessage(message);
      });
    },
    onWebSocketClose: () => onConnectionChange(false),
  });

  return client;
};
