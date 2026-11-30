package ma.formation.batch.springbatchtp.steps;

import ma.formation.batch.springbatchtp.statistiques.StatisticsTasklet;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class StatisticsStepConfig {

    @Bean
    public Step statisticsStep(JobRepository jobRepository,
                               PlatformTransactionManager transactionManager,
                               StatisticsTasklet tasklet) {
        return new StepBuilder("statisticsStep", jobRepository)
                .tasklet(tasklet, transactionManager)
                .build();
    }
}
