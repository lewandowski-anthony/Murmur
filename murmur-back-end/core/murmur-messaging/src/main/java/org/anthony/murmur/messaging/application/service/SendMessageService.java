package org.anthony.murmur.messaging.application.service;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.anthony.murmur.messaging.application.port.in.SendMessageUseCase;
import org.anthony.murmur.messaging.application.port.in.MessageModerationUseCase;
import org.anthony.murmur.messaging.application.port.out.ConversationOutputPort;
import org.anthony.murmur.messaging.application.port.out.MessageOutputPort;
import org.anthony.murmur.messaging.application.port.out.UserMessageOutputPort;
import org.anthony.murmur.messaging.domain.exception.MessageException;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.ModerationResult;

@RequiredArgsConstructor
public class SendMessageService implements SendMessageUseCase {

    private final MessageOutputPort messageOutputPort;
    private final UserMessageOutputPort userMessageRepository;
    private final ConversationOutputPort conversationOutputPort;

    private final MessageModerationUseCase moderationUseCase;

    @Override
    public Message sendMessage(UUID senderId, UUID conversationId, String content) {

        if (!userMessageRepository.senderExists(senderId)) {
            throw new MessageException("Recipient does not exist");
        }

        if (!conversationOutputPort.conversationExists(conversationId)) {
            throw new MessageException("Conversation does not exist");
        }

        if(!conversationOutputPort.isUserParticipant(senderId, conversationId)) {
            throw new MessageException("Sender is not a participant of the conversation");
        }

        ModerationResult moderationResult = moderationUseCase.moderateMessage(content);
        if(!moderationResult.approved()) {
            throw new MessageException("Message content is not approved by moderation : " + moderationResult.reason());
        }

        Message message = new Message(senderId, conversationId, content);
        return messageOutputPort.saveMessage(message);
    }
}
