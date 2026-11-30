package ma.formation.batch.springbatchtp.writer;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.infrastructure.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class BatchWriter {

    @Bean
    public JdbcBatchItemWriter<Client> writer(DataSource dataSource) {
        JdbcBatchItemWriter<Client> writer = new JdbcBatchItemWriter<>();
        writer.setDataSource(dataSource);
        writer.setSql("""
                INSERT INTO CLIENTS
                (nom,prenom,email)
                VALUES
                (:nom,:prenom,:email)
                """);
        writer.setItemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>());
        return writer;
    }
}
