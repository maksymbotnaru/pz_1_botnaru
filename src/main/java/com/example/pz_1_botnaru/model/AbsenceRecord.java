package com.example.pz_1_botnaru.model;

import java.time.LocalDate;

public record AbsenceRecord(
        String group,
        String studentName,
        LocalDate date,
        AbsenceCategory category
) {}