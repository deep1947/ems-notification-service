package net.javaguides.ems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {

    @Autowired
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmployeeWelcomeMail(String toEmail, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Welcome to the Company!");
        message.setText(
                "Hi " + name + ",\n\n" +
                        "Your employee profile has been created successfully.\n\n" +
                        "Regards,\nEMS Team"
        );

        mailSender.send(message);
        System.out.println("📧 Email Sent to "+ toEmail + " successfully");
    }
}
