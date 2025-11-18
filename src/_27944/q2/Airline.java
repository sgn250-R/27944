package _27944.q2;

import java.util.Date;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;


    public Airline(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail) {super(id, createdDate, updatedDate, airportName, code, location);
        setAirlineName(airlineName);
        setAirlineCode(airlineCode);
        setContactEmail(contactEmail);
    }


    public String getAirlineName() {
        return airlineName;
    }
    public String getAirlineCode() {
        return airlineCode;
    }
    public String getContactEmail() {
        return contactEmail;
    }


    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            System.out.println("Airline name cannot be empty.");
        }
        this.airlineName = airlineName;
    }

    public void setAirlineCode(String airlineCode) {
        if (airlineCode == null || !airlineCode.matches("^[A-Za-z]{2,4}$")) {
            System.out.println("Airline code must be 2-4 letters.");
        }
        this.airlineCode = airlineCode;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
        }
        this.contactEmail = contactEmail;
    }
}
