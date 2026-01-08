package com.attendence;

import java.time.LocalDate;
import java.util.*;

public class AttendenceService {

    private List<Student> students = new ArrayList<>();
    private List<Attendence> attendanceList = new ArrayList<>();

    // Add student
    public void addStudent(int id, String name) {
        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    // Mark attendance
    public void markAttendance(LocalDate date) {
        Scanner sc = new Scanner(System.in);

        for (Student s : students) {
            System.out.print("Is " + s.getName() + " present? (true/false): ");
            boolean present = sc.nextBoolean();
            attendanceList.add(new Attendence(s.getId(), date, present));
        }
    }

    // Daily report
    public void viewDailyReport(LocalDate date) {
        System.out.println("Attendance on " + date);
        for (Attendence a : attendanceList) {
            if (a.getDate().equals(date)) {
                System.out.println("Student ID: " + a.getStudentId() +
                        " | Present: " + a.isPresent());
            }
        }
    }

    // Attendance percentage
    public void viewAttendancePercentage(int studentId) {
        int total = 0, presentCount = 0;

        for (Attendence a : attendanceList) {
            if (a.getStudentId() == studentId) {
                total++;
                if (a.isPresent()) presentCount++;
            }
        }

        if (total == 0) {
            System.out.println("No attendance records found.");
            return;
        }

        double percentage = (presentCount * 100.0) / total;
        System.out.println("Attendance Percentage: " + percentage + "%");
    }
}