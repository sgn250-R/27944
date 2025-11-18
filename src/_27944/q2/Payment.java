package _27944.q2;

import java.util.Date;

public class Payment extends Booking {
    private Date paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender, Date bookingDate, String seatNumber, String travelClass, Date paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, bookingDate, seatNumber, travelClass);
        setPaymentDate(paymentDate);
        setPaymentMethod(paymentMethod);
        setAmountPaid(amountPaid);
    }


    public Date getPaymentDate() {
        return paymentDate;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public double getAmountPaid() {
        return amountPaid;
    }


    public void setPaymentDate(Date paymentDate) {
        if (paymentDate == null) {
            System.out.println("Payment date cannot be null.");
        }
        this.paymentDate = paymentDate;
    }
    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            System.out.println("Payment method cannot be empty.");
        }
        this.paymentMethod = paymentMethod;
    }
    public void setAmountPaid(double amountPaid) {
        if (amountPaid < 0) {
            System.out.println("Amount paid cannot be negative.");
        }
        this.amountPaid = amountPaid;
    }
}
