package ma.formation.jms.messagingjms;

import ma.formation.jms.messagingjms.model.Email;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.core.JmsTemplate;

@SpringBootApplication
public class MessagingJmsApplication implements CommandLineRunner {

    private final JmsTemplate jmsTemplate;

    public MessagingJmsApplication(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public static void main(String[] args) {
        SpringApplication.run(MessagingJmsApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("*** Envoi du message");
        jmsTemplate.convertAndSend("mailbox",
                new Email("info@example.com", "Hello from Spring JMS Artemis"));
        System.out.println("*** Message envoyé");
    }
}
