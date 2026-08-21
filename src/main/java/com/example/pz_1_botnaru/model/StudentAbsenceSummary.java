package com.example.pz_1_botnaru.model;

import java.util.Map;

public class StudentAbsenceSummary {
    private String studentName;
    private String group;
    private int totalAbsences;
    private Map<String, Integer> absencesByCategory;

    public StudentAbsenceSummary(String studentName, String group, int totalAbsences, Map<String, Integer> absencesByCategory) {
        this.studentName = studentName;
        this.group = group;
        this.totalAbsences = totalAbsences;
        this.absencesByCategory = absencesByCategory;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getGroup() {
        return group;
    }

    public int getTotalAbsences() {
        return totalAbsences;
    }

    public Map<String, Integer> getAbsencesByCategory() {
        return absencesByCategory;
    }

    @Override
    public String toString() {
        return "StudentAbsenceSummary{" +
                "studentName='" + studentName + '\'' +
                ", group='" + group + '\'' +
                ", totalAbsences=" + totalAbsences +
                ", absencesByCategory=" + absencesByCategory +
                '}';
    }
}