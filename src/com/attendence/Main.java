package com.attendence;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AttendenceService service = new AttendenceService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Daily Report");
            System.out.println("4. View Attendance Percentage");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    service.addStudent(id, name);
                    break;

                case 2:
                    service.markAttendance(LocalDate.now());
                    break;

                case 3:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.next());
                    service.viewDailyReport(date);
                    break;

                case 4:
                    System.out.print("Enter student id: ");
                    int sid = sc.nextInt();
                    service.viewAttendancePercentage(sid);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
