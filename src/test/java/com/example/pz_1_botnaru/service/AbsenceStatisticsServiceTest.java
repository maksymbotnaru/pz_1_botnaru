package com.example.pz_1_botnaru.service;

import com.example.pz_1_botnaru.model.AbsenceCategory;
import com.example.pz_1_botnaru.model.AbsenceRecord;
import com.example.pz_1_botnaru.model.StudentAbsenceSummary;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbsenceStatisticsServiceTest {

    private final AbsenceStatisticsService statisticsService = new AbsenceStatisticsService();

    @Test
    void testCalculateStatistics() {
        List<AbsenceRecord> mockRecords = List.of(
                new AbsenceRecord("ІП-11", "Іванов Іван", LocalDate.now(), AbsenceCategory.SICK),
                new AbsenceRecord("ІП-11", "Іванов Іван", LocalDate.now().minusDays(1), AbsenceCategory.VACATION),
                new AbsenceRecord("ІП-11", "Петров Петро", LocalDate.now(), AbsenceCategory.INFIRMARY)
        );

        List<StudentAbsenceSummary> summaries = statisticsService.calculateStatistics(mockRecords);

        assertEquals(2, summaries.size());

        StudentAbsenceSummary ivanovSummary = summaries.stream()
                .filter(s -> s.getStudentName().equals("Іванов Іван"))
                .findFirst()
                .orElseThrow();

        assertEquals(2, ivanovSummary.getTotalAbsences());
        assertEquals(1, ivanovSummary.getAbsencesByCategory().get("SICK"));
    }
}