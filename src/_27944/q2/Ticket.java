package _27944.q2;

import java.util.Date;

public final class Ticket extends Payment {
    private String ticketNumber;
    private Date issueDate;

    public Ticket(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender, Date bookingDate, String seatNumber, String travelClass, Date paymentDate, String paymentMethod, double amountPaid, String ticketNumber, Date issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        setTicketNumber(ticketNumber);
        setIssueDate(issueDate);
    }


    public String getTicketNumber() {
        return ticketNumber;
    }
    public Date getIssueDate() {
        return issueDate;
    }


    public void setTicketNumber(String ticketNumber) {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            System.out.println("Ticket number cannot be empty.");
        }
        this.ticketNumber = ticketNumber;
    }
    public void setIssueDate(Date issueDate) {
        if (issueDate == null) {
            System.out.println("Issue date cannot be null.");
        }
        this.issueDate = issueDate;
    }


    public double calculateFare(double taxes, double discounts) {
        double baseFare = getBaseFare();
        double finalFare = baseFare + taxes - discounts;
        return (finalFare > 0) ? finalFare : 0;
    }
}
