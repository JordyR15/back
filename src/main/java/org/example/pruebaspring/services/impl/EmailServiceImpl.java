package org.example.pruebaspring.services.impl;

import org.example.pruebaspring.services.IEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements IEmailService {
     @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendPasswordResetEmail(String to, String token) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject("Solicitud de Restablecimiento de Contraseña");

            String resetUrl = "http://localhost:3000/reset-password?token=" + token;

            String emailBody = String.format(
                    "Hola,\n\n" +
                            "Has solicitado restablecer tu contraseña. Haz clic en el siguiente enlace para continuar:\n" +
                            "%s\n\n" +
                            "Si no solicitaste esto, por favor ignora este correo.\n\n" +
                            "Gracias.",
                    resetUrl
            );

            message.setText(emailBody);
            mailSender.send(message);

        } catch (Exception e) {
            System.err.println("Error al enviar el correo de restablecimiento: " + e.getMessage());

        }
    }
}
    