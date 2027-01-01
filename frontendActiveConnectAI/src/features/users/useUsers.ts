import { useQuery } from '@tanstack/react-query';
import { userApi } from './userApi';

export const useUsers = () =>
  useQuery({
    queryKey: ['users'],
    queryFn: userApi.getAll,
    staleTime: 1000 * 60 * 5, // 5 minute
  });
