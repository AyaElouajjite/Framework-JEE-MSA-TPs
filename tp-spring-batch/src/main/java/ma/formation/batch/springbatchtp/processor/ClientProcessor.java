package ma.formation.batch.springbatchtp.processor;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class ClientProcessor implements ItemProcessor<Client, Client> {

    @Override
    public Client process(Client client) {
        client.setNom(client.getNom().toUpperCase());
        client.setPrenom(client.getPrenom().toUpperCase());
        return client;
    }
}
