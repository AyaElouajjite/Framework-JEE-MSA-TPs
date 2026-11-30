package ma.formation.batch.springbatchtp.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BatchConfig {

    @Bean
    public Job clientJob(JobRepository jobRepository,
                         Step importClienStep,
                         Step statisticsStep,
                         Step pdfReportStep) {
        return new JobBuilder("clientJob", jobRepository)
                .start(importClienStep)
                .next(statisticsStep)
                .next(pdfReportStep)
                .build();
    }
}
