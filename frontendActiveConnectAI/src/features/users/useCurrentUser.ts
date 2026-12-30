import { queryOptions, useQuery } from '@tanstack/react-query';
import { userApi } from './userApi';

export const currentUserOptions = queryOptions({
  queryKey: ['currentUser'],
  queryFn: userApi.getProfile,
  staleTime: 1000 * 60 * 5, // 5 minute
});

export const useCurrentUser = () => useQuery(currentUserOptions);
