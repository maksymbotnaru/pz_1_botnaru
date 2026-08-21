package com.example.pz_1_botnaru.model;

import lombok.Getter;

@Getter
public enum AbsenceCategory {

    SICK("хворий", "х"),
    INFIRMARY("санчастина", "сч"),
    BUSINESS_TRIP("відрядження", "вд"),
    VACATION("відпустка", "вп"),
    UNKNOWN("невідомо", "");

    private final String fullName;
    private final String shortCode;

    AbsenceCategory(String fullName, String shortCode) {
        this.fullName = fullName;
        this.shortCode = shortCode;
    }

    public static AbsenceCategory fromCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }

        String clean = code.trim().toLowerCase();

        for (AbsenceCategory category : values()) {
            if (category.fullName.equalsIgnoreCase(clean) || category.shortCode.equalsIgnoreCase(clean)) {
                return category;
            }
        }

        return UNKNOWN;
    }
}