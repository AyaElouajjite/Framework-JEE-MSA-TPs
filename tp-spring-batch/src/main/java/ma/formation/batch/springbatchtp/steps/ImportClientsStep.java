package ma.formation.batch.springbatchtp.steps;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class ImportClientsStep {

    @Bean
    public Step importClienStep(JobRepository jobRepository,
                                PlatformTransactionManager transactionManager,
                                FlatFileItemReader<Client> reader,
                                ItemProcessor<Client, Client> processor,
                                JdbcBatchItemWriter<Client> writer) {
        return new StepBuilder("importClienStep", jobRepository)
                .<Client, Client>chunk(5, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
