package com.example.crm.controller;

import com.example.crm.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final WhatsAppService whatsAppService;

    @GetMapping("/whatsapp")
    public String testWhatsApp() {
        whatsAppService.sendMessage("+919075018459", "Test message from Spring Boot");
        return "Sent";
    }
}