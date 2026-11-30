package ma.formation.batch.springbatchtp.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;

@Component
public class PdfReportTasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        Long totalClients = (Long) chunkContext
                .getStepContext()
                .getStepExecution()
                .getJobExecution()
                .getExecutionContext()
                .get("totalClients");

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream("rapport-clients.pdf"));
        document.open();
        document.add(new Paragraph("RAPPORT D'IMPORT"));
        document.add(new Paragraph("----------------------"));
        document.add(new Paragraph("Nombre total de clients : " + totalClients));
        document.close();

        System.out.println("Rapport PDF généré.");
        return RepeatStatus.FINISHED;
    }
}
