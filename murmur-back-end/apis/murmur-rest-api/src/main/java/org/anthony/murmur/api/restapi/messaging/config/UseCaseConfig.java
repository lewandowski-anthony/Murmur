package org.anthony.murmur.api.restapi.messaging.config;

import org.anthony.murmur.messaging.application.port.in.CreateConversationUseCase;
import org.anthony.murmur.messaging.application.port.in.GetConversationMessagesUseCase;
import org.anthony.murmur.messaging.application.port.in.GetConversationUseCase;
import org.anthony.murmur.messaging.application.port.in.MessageModerationUseCase;
import org.anthony.murmur.messaging.application.port.in.SendMessageUseCase;
import org.anthony.murmur.messaging.application.port.out.BlockedWordOutputPort;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.messaging.application.service.GetConversationMessagesService;
import org.anthony.murmur.messaging.application.service.MessageModerationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.anthony.murmur.messaging.application.service.CreateConversationService;
import org.anthony.murmur.messaging.application.service.GetConversationService;
import org.anthony.murmur.messaging.application.service.SendMessageService;


@Configuration
public class UseCaseConfig {

    @Bean
    public CreateConversationUseCase createConversationUseCase(
            UserMessageOutputPort userMessageOutputPort,
            ConversationOutputPort conversationOutputPort) {

        return new CreateConversationService(
                userMessageOutputPort,
                conversationOutputPort
        );
    }

    @Bean
    public GetConversationUseCase getConversationUseCase(
            ConversationOutputPort conversationOutputPort) {
        return new GetConversationService(conversationOutputPort);
    }

    @Bean
    public MessageModerationUseCase messageModerationUseCase(
            MessageOutputPort messageOutputPort,
            BlockedWordOutputPort blockedWordOutputPort) {

        return new MessageModerationService(
                messageOutputPort,
                blockedWordOutputPort
        );
    }

    @Bean
    public SendMessageUseCase sendMessageUseCase(
            MessageOutputPort messageOutputPort,
            UserMessageOutputPort userMessageOutputPort,
            ConversationOutputPort conversationOutputPort,
            MessageModerationUseCase moderationUseCase) {

        return new SendMessageService(
                messageOutputPort,
                userMessageOutputPort,
                conversationOutputPort,
                moderationUseCase
        );
    }

    @Bean
    public GetConversationMessagesUseCase getConversationMessagesUseCase(
            ConversationOutputPort conversationOutputPort,
            MessageOutputPort messageOutputPort) {

        return new GetConversationMessagesService(
                conversationOutputPort,
                messageOutputPort
        );
    }
}
