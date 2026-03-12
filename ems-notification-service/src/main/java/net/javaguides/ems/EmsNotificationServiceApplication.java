package net.javaguides.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;


@EnableKafka
@SpringBootApplication
public class EmsNotificationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmsNotificationServiceApplication.class, args);
	}

}
