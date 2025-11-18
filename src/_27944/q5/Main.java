package _27944.q5;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date now = new Date();


        String institutionName = "Global University";
        String instCode = "GU";
        String address = "1 University Ave";
        String deptName = "Computer Science";
        String deptHead = "Dr. Alice Smith";
        String courseName = "Object-Oriented Programming";
        String courseCode = "CS101";
        int credits = 3;
        String instructorName = "Prof. Bob Jones";
        String instEmail = "bjones@gu.edu";
        String instPhone = "1234567890";
        String studentName = "John Doe";
        String studentID = "S12345";
        int studentAge = 20;
        String sessionTopic = "Inheritance";
        String sessionID = "SESS001";


        String leaveReason = "Doctor's Appointment";
        boolean leaveApproved = true;

        System.out.println("ID:27944 --- Attendance Management System ---");
        System.out.println("Course: " + courseName + " (" + courseCode + ")");
        System.out.println("Student: " + studentName + " (ID: " + studentID + ")");
        System.out.println("----------------------------------------");


        System.out.print("Enter attendance status for session '" + sessionTopic + "' (Present/Absent): ");
        String attendanceStatus = scanner.nextLine();

        System.out.print("Enter total sessions attended SO FAR (e.g., 8): ");

        int totalPresent = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter total sessions missed SO FAR (e.g., 1): ");

        int totalAbsent = Integer.parseInt(scanner.nextLine());


        if (attendanceStatus.equalsIgnoreCase("Present")) {
            totalPresent++;
        } else if (attendanceStatus.equalsIgnoreCase("Absent")) {
            totalAbsent++;
        }

        System.out.println("----------------------------------------");


        AttendanceSummary summary = new AttendanceSummary(
                1, now, now,
                institutionName, instCode, address,
                deptName, deptHead,
                courseName, courseCode, credits,
                instructorName, instEmail, instPhone,
                studentName, studentID, studentAge,
                now, sessionTopic,
                sessionID, attendanceStatus,
                now, leaveReason, leaveApproved,
                now, totalPresent, totalAbsent
        );


        double attendancePercentage = summary.generateSummary();

        System.out.println("\n...Generating Report...\n");
        System.out.println(summary.toString());

        System.out.println("--- SUMMARY PERCENTAGE ---");
        System.out.println(" Attendance: \t" + String.format("%.2f", attendancePercentage) + "%\n");
        System.out.println("--------------------------------------");

        scanner.close();
    }
}
