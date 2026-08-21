package com.example.pz_1_botnaru.service;

import com.example.pz_1_botnaru.model.AbsenceCategory;
import com.example.pz_1_botnaru.model.AbsenceRecord;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GoogleSheetsReaderService {

    private final Sheets sheetsService;

    @Value("${google.sheets.spreadsheet-id}")
    private String spreadsheetId;

    @Value("${google.sheets.range:Sheet1!A1:Z100}")
    private String range;

    public List<AbsenceRecord> readAbsenceRecords() throws IOException {
        ValueRange response = sheetsService.spreadsheets().values()
                .get(spreadsheetId, range)
                .execute();

        List<List<Object>> values = response.getValues();
        List<AbsenceRecord> records = new ArrayList<>();

        if (values == null || values.isEmpty()) {
            return records;
        }

        List<Object> headerRow = values.get(0);
        List<LocalDate> dates = new ArrayList<>();

        for (int col = 2; col < headerRow.size(); col++) {
            String dateStr = headerRow.get(col).toString().trim();
            try {
                dates.add(LocalDate.parse(dateStr));
            } catch (Exception e) {
                dates.add(null);
            }
        }

        for (int rowIdx = 1; rowIdx < values.size(); rowIdx++) {
            List<Object> row = values.get(rowIdx);
            if (row.size() < 2) continue;

            String group = row.get(0).toString().trim();
            String studentName = row.get(1).toString().trim();

            if (group.isEmpty() || studentName.isEmpty()) continue;

            for (int colIdx = 2; colIdx < row.size(); colIdx++) {
                int dateIdx = colIdx - 2;
                if (dateIdx >= dates.size() || dates.get(dateIdx) == null) continue;

                String cellValue = row.get(colIdx).toString();
                AbsenceCategory category = AbsenceCategory.fromCode(cellValue);

                if (category != null) {
                    records.add(new AbsenceRecord(group, studentName, dates.get(dateIdx), category));
                }
            }
        }

        return records;
    }
}