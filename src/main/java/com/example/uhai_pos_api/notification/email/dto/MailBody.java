package com.example.uhai_pos_api.notification.email.dto;

import lombok.Builder;
@Builder
public record MailBody(String to, String subject, String text) {
}
