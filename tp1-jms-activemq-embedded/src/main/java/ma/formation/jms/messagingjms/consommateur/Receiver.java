package ma.formation.jms.messagingjms.consommateur;

import ma.formation.jms.messagingjms.model.Email;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class Receiver {

    @JmsListener(destination = "mailbox")
    public void receiveMessage(Email email) {
        System.out.println("---- message reçu: <" + email + ">");
    }
}
