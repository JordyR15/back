package org.example.pruebaspring.services;

public interface IEmailService {
    void sendPasswordResetEmail(String to, String token);
}
    