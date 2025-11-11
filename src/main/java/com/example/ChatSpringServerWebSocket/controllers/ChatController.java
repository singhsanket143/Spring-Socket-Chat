package com.example.ChatSpringServerWebSocket.controllers;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.example.ChatSpringServerWebSocket.dtos.SendMessageRequestDTO;
import com.example.ChatSpringServerWebSocket.dtos.SendMessageResponseDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class ChatController {
    
    private final SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/messages/send")
    public void sendMessage(SendMessageRequestDTO requestDTO) {

        log.info("Received message content: {}, sender: {}", requestDTO.getContent(), requestDTO.getSender());
        SendMessageResponseDTO responseDTO = SendMessageResponseDTO
                .builder()
                .content("Message received successfully from " + requestDTO.getSender() + ": " + requestDTO.getContent())
                .sender(requestDTO.getSender())
                .build();
        log.info("Sending message to room: {}", "/topic/messages/"+requestDTO.getRoomId());
        simpMessagingTemplate.convertAndSend("/topic/messages/"+requestDTO.getRoomId(), responseDTO);

    }
}
