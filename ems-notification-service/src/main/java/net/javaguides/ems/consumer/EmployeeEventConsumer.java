package net.javaguides.ems.consumer;

import net.javaguides.ems.dto.EmployeeCreatedEvent;
import net.javaguides.ems.service.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEventConsumer {

    private final EmailService emailService;

    public EmployeeEventConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = "employee-events",
            groupId = "ems-notification-group"
    )
    public void consumeEmployeeCreated(EmployeeCreatedEvent event) {

        emailService.sendEmployeeWelcomeMail(
                event.getEmail(),
                event.getFirstName()
        );
    }
}