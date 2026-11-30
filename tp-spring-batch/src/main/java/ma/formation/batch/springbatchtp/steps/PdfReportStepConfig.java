package ma.formation.batch.springbatchtp.steps;

import ma.formation.batch.springbatchtp.pdf.PdfReportTasklet;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class PdfReportStepConfig {

    @Bean
    public Step pdfReportStep(JobRepository jobRepository,
                              PlatformTransactionManager transactionManager,
                              PdfReportTasklet tasklet) {
        return new StepBuilder("pdfReportStep", jobRepository)
                .tasklet(tasklet, transactionManager)
                .build();
    }
}
