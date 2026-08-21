package com.example.pz_1_botnaru;

import com.example.pz_1_botnaru.model.AbsenceRecord;
import com.example.pz_1_botnaru.service.EmailService;
import com.example.pz_1_botnaru.service.GoogleSheetsReaderService;
import com.example.pz_1_botnaru.service.ReportGeneratorService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConsoleRunner implements CommandLineRunner {

    private final GoogleSheetsReaderService readerService;
    private final ReportGeneratorService reportGeneratorService;
    private final EmailService emailService;

    public ConsoleRunner(GoogleSheetsReaderService readerService,
                         ReportGeneratorService reportGeneratorService,
                         EmailService emailService) {
        this.readerService = readerService;
        this.reportGeneratorService = reportGeneratorService;
        this.emailService = emailService;
    }

    @Override
    public void run(String... args) {
        try {
            System.out.println("=== 1. Читання даних з Google Sheets ===");
            List<AbsenceRecord> records = readerService.readAbsenceRecords();

            System.out.println("=== 2. Генерація тексту звіту ===");
            String reportText = reportGeneratorService.generateTextReport(records);
            System.out.println(reportText);

            System.out.println("=== 3. Відправка пошти ===");
            emailService.sendAbsenceReport(reportText);

        } catch (Exception e) {
            System.err.println("Помилка виконання: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
