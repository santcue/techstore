package com.techstore.inventory.port;

public interface EmailSender {
    void send(String to, String subject, String body);
}
