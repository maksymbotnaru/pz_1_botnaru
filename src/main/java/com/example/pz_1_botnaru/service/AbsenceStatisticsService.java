package com.example.pz_1_botnaru.service;

import com.example.pz_1_botnaru.model.AbsenceRecord;
import com.example.pz_1_botnaru.model.StudentAbsenceSummary;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AbsenceStatisticsService {

    public List<StudentAbsenceSummary> calculateStatistics(List<AbsenceRecord> records) {
        Map<String, List<AbsenceRecord>> groupedByStudent = records.stream()
                .collect(Collectors.groupingBy(AbsenceRecord::studentName));

        List<StudentAbsenceSummary> summaries = new ArrayList<>();

        for (Map.Entry<String, List<AbsenceRecord>> entry : groupedByStudent.entrySet()) {
            String studentName = entry.getKey();
            List<AbsenceRecord> studentRecords = entry.getValue();

            String group = studentRecords.get(0).group();
            int total = studentRecords.size();

            Map<String, Integer> byCategory = new HashMap<>();
            for (AbsenceRecord record : studentRecords) {
                String category = record.category() != null ? record.category().name() : "UNKNOWN";
                byCategory.put(category, byCategory.getOrDefault(category, 0) + 1);
            }

            summaries.add(new StudentAbsenceSummary(studentName, group, total, byCategory));
        }

        return summaries;
    }
}