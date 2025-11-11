package com.example.ChatSpringServerWebSocket.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendMessageResponseDTO {
    
    private String content;
    private String sender;
}
