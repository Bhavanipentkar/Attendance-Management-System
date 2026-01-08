package com.attendence;

import java.time.LocalDate;

public class Attendence {
    private int studentId;
    private LocalDate date;
    private boolean present;

    public Attendence(int studentId, LocalDate date, boolean present) {
        this.studentId = studentId;
        this.date = date;
        this.present = present;
    }

    public int getStudentId() {
        return studentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isPresent() {
        return present;
    }
}
