package com.techstore.inventory.adapter.memory;

import com.techstore.inventory.port.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogEmailSender implements EmailSender {
    private static final Logger log = LoggerFactory.getLogger(LogEmailSender.class);

    @Override
    public void send(String to, String subject, String body) {
        // Simula el envío, apto para Sonar y pruebas
        log.info("Email -> to: {}, subject: {}, body: {}", to, subject, body);
    }
}
