package com.example.pz_1_botnaru.service;

import com.example.pz_1_botnaru.model.AbsenceRecord;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportGeneratorService {

    public String generateTextReport(List<AbsenceRecord> records) {
        if (records == null || records.isEmpty()) {
            return "Звіт про відсутність студентів:\nДані відсутні або всі студенти присутні.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("ЗВІТ ПРО ВІДСУТНІСТЬ СТУДЕНТІВ\n\n");

        Map<String, Long> totalByCategory = records.stream()
                .collect(Collectors.groupingBy(
                        r -> r.category() != null ? r.category().name() : "НЕВІДОМО",
                        Collectors.counting()
                ));

        sb.append("ЗАГАЛЬНА СТАТИСТИКА ПО КАТЕГОРІЯХ:\n");
        totalByCategory.forEach((category, count) ->
                sb.append(String.format("- %s: %d\n", category, count))
        );
        sb.append("\n-----------------------------------\n\n");

        sb.append("СПИСКИ ВІДСУТНІХ ПО ГРУПАХ:\n\n");

        Map<String, List<AbsenceRecord>> byGroup = records.stream()
                .collect(Collectors.groupingBy(AbsenceRecord::group));

        for (Map.Entry<String, List<AbsenceRecord>> groupEntry : byGroup.entrySet()) {
            String groupName = groupEntry.getKey();
            List<AbsenceRecord> groupRecords = groupEntry.getValue();

            sb.append(String.format("Група: %s\n", groupName));


            Map<String, List<String>> studentsByCategory = groupRecords.stream()
                    .collect(Collectors.groupingBy(
                            r -> r.category() != null ? r.category().name() : "НЕВІДОМО",
                            Collectors.mapping(AbsenceRecord::studentName, Collectors.toList())
                    ));

            for (Map.Entry<String, List<String>> catEntry : studentsByCategory.entrySet()) {
                String category = catEntry.getKey();
                List<String> uniqueStudents = catEntry.getValue().stream().distinct().collect(Collectors.toList());

                sb.append(String.format("  • %s (%d): %s\n",
                        category,
                        uniqueStudents.size(),
                        String.join(", ", uniqueStudents)));
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
