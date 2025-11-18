package _27944.q2;

import java.util.Date;

public class Booking extends Passenger {
    private Date bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender, Date bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender);
        setBookingDate(bookingDate);
        setSeatNumber(seatNumber);
        setTravelClass(travelClass);
    }


    public Date getBookingDate() {
        return bookingDate;
    }
    public String getSeatNumber() {
        return seatNumber;
    }
    public String getTravelClass() {
        return travelClass;
    }


    public void setBookingDate(Date bookingDate) {
        if (bookingDate == null) {
            System.out.println("Booking date cannot be null.");
        }
        this.bookingDate = bookingDate;
    }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            System.out.println("Seat number cannot be empty.");
        }
        this.seatNumber = seatNumber;
    }

    public void setTravelClass(String travelClass) {
        if (travelClass == null || (!travelClass.equalsIgnoreCase("Economy") && !travelClass.equalsIgnoreCase("Business") && !travelClass.equalsIgnoreCase("First"))) {
            System.out.println("Travel class must be 'Economy', 'Business', or 'First'.");
        }
        this.travelClass = travelClass;
    }
}
