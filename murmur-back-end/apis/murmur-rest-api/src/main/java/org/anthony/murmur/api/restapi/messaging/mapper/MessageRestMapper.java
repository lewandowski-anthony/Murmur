package org.anthony.murmur.api.restapi.messaging.mapper;

import java.util.List;

import org.anthony.murmur.api.restapi.messaging.dto.response.MessageResponse;
import org.anthony.murmur.messaging.domain.model.Message;
import org.anthony.murmur.messaging.domain.model.PageResult;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

@Mapper(componentModel = "spring")
public interface MessageRestMapper {

    MessageResponse toResponse(Message message);

    default Page<MessageResponse> toPageResponse(
        PageResult<Message> pageResult
    ) {
        List<MessageResponse> content = pageResult.content()
            .stream()
            .map(this::toResponse)
            .toList();

        return new PageImpl<>(
            content,
            PageRequest.of(pageResult.page(), pageResult.size()),
            pageResult.totalElements()
        );
    }
}
