package org.anthony.murmur.api.restapi.common.advice;

import org.springframework.core.MethodParameter;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@ControllerAdvice
@CrossOrigin(
    exposedHeaders = {
        "X-Page-Number",
        "X-Page-Size",
        "X-Total-Elements",
        "X-Total-Pages",
        "X-Number-Of-Elements",
        "X-First",
        "X-Last"
    }
)
public class PaginationResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            Class<? extends HttpMessageConverter<?>> converterType
    ) {
        return Page.class.isAssignableFrom(returnType.getParameterType());
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response
    ) {
        if (!(body instanceof Page<?> page)) {
            return body;
        }

        response.getHeaders().set("X-Page-Number", String.valueOf(page.getNumber()));
        response.getHeaders().set("X-Page-Size", String.valueOf(page.getSize()));
        response.getHeaders().set("X-Total-Elements", String.valueOf(page.getTotalElements()));
        response.getHeaders().set("X-Total-Pages", String.valueOf(page.getTotalPages()));
        response.getHeaders().set("X-Number-Of-Elements", String.valueOf(page.getNumberOfElements()));
        response.getHeaders().set("X-First", String.valueOf(page.isFirst()));
        response.getHeaders().set("X-Last", String.valueOf(page.isLast()));

        return page.getContent();
    }
}
