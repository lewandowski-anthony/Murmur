package org.anthony.murmur.api.restapi.messaging.controller;

import java.util.UUID;

import jakarta.validation.Valid;
import org.anthony.murmur.api.restapi.messaging.dto.request.SendMessageRequest;
import org.anthony.murmur.api.restapi.messaging.dto.response.MessageResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

@Validated
    @RequestMapping("/api/conversations/{conversationId}/messages")
    public interface MessageController {

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        MessageResponse sendMessage(
            @PathVariable("conversationId") UUID conversationId,
            @Valid @RequestBody SendMessageRequest request
        );

        @GetMapping
        Page<MessageResponse> getMessages(
            @PathVariable("conversationId") UUID conversationId,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "50") int size
        );
    }
