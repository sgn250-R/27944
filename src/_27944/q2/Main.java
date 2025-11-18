package _27944.q2;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Date now = new Date();
        String airportName = "Kanombe Air Port";
        String airportCode = "KAP";
        String location = "Kigali, Rwanda";
        String airlineName = "RwandAir";
        String airlineCode = "RAIR";
        String email = "rwandair@gmail.com";
        String flightNum = "Boeing737";
        String departure = "Kigali";
        String destination = "Doha";
        double baseFare = 500.00;
        String pilotName = "Mugabo Fred";
        String license = "PL98765";
        int expYears = 15;
        String crewName = "Cyiza Nestor";
        String role = "Lead Attendant";
        String shift = "Day";

        System.out.println();
        System.out.println("ID:27944 2. FLIGHT BOOKING SYSTEM");
        System.out.println("---------------------");


        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine();

        System.out.print("Enter Passenger Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Passenger Gender (Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("Enter Travel Class (Economy/Business/First): ");
        String travelClass = scanner.nextLine();

        System.out.print("Enter Desired Seat (ex: 12A): ");
        String seatNumber = scanner.nextLine();

        System.out.print("Enter Payment Method: ");
        String paymentMethod = scanner.nextLine();


        Ticket myTicket = new Ticket(1, now, now, airportName, airportCode, location, airlineName, airlineCode, email, flightNum, departure, destination, baseFare, pilotName, license, expYears, crewName, role, shift, passengerName, age, gender, now, seatNumber, travelClass, now, paymentMethod, 0.0, "TKT" + System.currentTimeMillis(), now );

        double taxes = 75.50;
        double discount = 25.00;

        double finalFare = myTicket.calculateFare(taxes, discount);

        myTicket.setAmountPaid(finalFare);

        System.out.println("Booking Successful!");
        System.out.println();

        System.out.println("TICKET CONFIRMED");
        System.out.println("----------------");
        System.out.println(" Passenger: " + myTicket.getPassengerName());
        System.out.println(" Flight: " + myTicket.getFlightNumber());
        System.out.println(" From: " + myTicket.getDeparture());
        System.out.println(" To: " + myTicket.getDestination());
        System.out.println(" Seat: " + myTicket.getSeatNumber() + " - " + myTicket.getTravelClass());
        System.out.println(" Ticket No: " + myTicket.getTicketNumber());
        System.out.println(" Issue Date: " + myTicket.getIssueDate());
        System.out.println();


        System.out.println("FARE DETAILS");
        System.out.println("------------");
        System.out.println(" Base Fare: " + String.format("%.2f", myTicket.getBaseFare()) + " Rwf");
        System.out.println(" Taxes: " + String.format("%.2f", taxes) + " Rwf");
        System.out.println(" Discount: " + String.format("%.2f", discount) + " Rwf");
        System.out.println(" Total Paid: " + String.format("%.2f", myTicket.getAmountPaid()) + " Rwf");

        scanner.close();
    }
}