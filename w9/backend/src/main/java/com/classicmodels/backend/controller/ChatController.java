package com.classicmodels.backend.controller;

import com.classicmodels.backend.common.ApiResponse;
import com.classicmodels.backend.dto.request.ChatRequest;
import com.classicmodels.backend.dto.response.ChatResponseDto;
import com.classicmodels.backend.service.ChatbotService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
  private final ChatbotService chatbotService;

  public ChatController(final ChatbotService chatbotService) {
    this.chatbotService = chatbotService;
  }

  @PostMapping
  public ApiResponse<ChatResponseDto> ask(@Valid @RequestBody final ChatRequest request) {
    return ApiResponse.ok("Chat response", new ChatResponseDto(chatbotService.answer(request.question())));
  }
}
