package org.anthony.murmur.api.restapi.messaging.controller;

import java.util.UUID;

import jakarta.validation.Valid;
import org.anthony.murmur.api.restapi.messaging.dto.request.CreateConversationRequest;
import org.anthony.murmur.api.restapi.messaging.dto.response.ConversationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Validated
    @RequestMapping("/api/conversations")
    public interface ConversationController {

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        ConversationResponse createConversation(
            @Valid @RequestBody CreateConversationRequest request
        );

        @GetMapping("/{id}")
        ConversationResponse getConversation(
            @PathVariable("id") UUID id
        );
    }
