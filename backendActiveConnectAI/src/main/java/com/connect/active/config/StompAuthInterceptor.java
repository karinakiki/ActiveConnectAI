package com.connect.active.config;

import com.connect.active.security.MyUserDetailsService;
import com.connect.active.service.implementation.GroupService;
import com.connect.active.service.implementation.JWTService;
import com.connect.active.service.interface_.GroupService_;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

import java.nio.file.AccessDeniedException;

@Component
@RequiredArgsConstructor
public class StompAuthInterceptor implements ChannelInterceptor {
   private final JWTService jwtService;
   private final MyUserDetailsService userDetailsService;
   private final GroupService_ groupService;

   @SneakyThrows
   @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel)
   {
       var accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
       if(accessor == null || accessor.getCommand()==null) return message;
       switch (accessor.getCommand())
       {
           case CONNECT -> authenticate(accessor);
           case SUBSCRIBE -> checkSubscribe(accessor);
           case SEND -> {
               String dest = accessor.getDestination();
               if(dest==null || !dest.startsWith("/app/"))
                   throw new AccessDeniedException("Forbidden destination");
           }
           default -> {}

       }
       return message;
   }
   private void authenticate(StompHeaderAccessor accessor)
   {
       String header = accessor.getFirstNativeHeader("Authorization");
       if(header==null||!header.startsWith("Bearer "))
            throw new BadCredentialsException("Missing token");
       String email = jwtService.extractEmail(header.substring(7));
       var user = userDetailsService.loadUserByUsername(email);
       accessor.setUser(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
   }
   private void checkSubscribe(StompHeaderAccessor accessor) throws AccessDeniedException {
       String dest = accessor.getDestination();
       if("/user/queue/messages".equals(dest))return;
       if(dest!=null && dest.matches("/topic/groups/\\d+") &&accessor.getUser()!=null)
       {
           Long groupId = Long.valueOf(dest.substring("/topic/groups/".length()));
           if(groupService.isMember(groupId, accessor.getUser().getName())) return;
       }
       throw new AccessDeniedException("Forbidden subscription");
       }
}
