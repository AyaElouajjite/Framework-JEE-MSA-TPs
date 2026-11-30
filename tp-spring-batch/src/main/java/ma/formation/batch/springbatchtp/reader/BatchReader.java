package ma.formation.batch.springbatchtp.reader;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class BatchReader {

    @Bean
    public FlatFileItemReader<Client> reader() {
        System.out.println("Début lecture");

        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setNames("nom", "prenom", "email");

        BeanWrapperFieldSetMapper<Client> mapper = new BeanWrapperFieldSetMapper<>();
        mapper.setTargetType(Client.class);

        DefaultLineMapper<Client> lineMapper = new DefaultLineMapper<>();
        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(mapper);

        return new FlatFileItemReader<>(new ClassPathResource("clients.csv"), lineMapper);
    }
}
