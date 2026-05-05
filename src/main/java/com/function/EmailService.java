package com.function;

import java.util.Properties;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSenderImpl mailSender;

    public EmailService() {
        this.mailSender = new JavaMailSenderImpl();

        mailSender.setHost(System.getenv("MAIL_HOST"));
        mailSender.setPort(Integer.parseInt(System.getenv("MAIL_PORT")));
        mailSender.setUsername(System.getenv("MAIL_USERNAME"));
        mailSender.setPassword(System.getenv("MAIL_PASSWORD"));

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
    }

    public void enviarBienvenida(String to, String nombre) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(System.getenv("MAIL_FROM"));
        message.setTo(to);
        message.setSubject("Bienvenido a la Biblioteca");
        message.setText("Hola " + nombre + ", tu cuenta ha sido creada correctamente.");

        mailSender.send(message);
    }
}
