package _27944.q2;

import java.util.Date;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;


    public Airport(int id, Date createdDate, Date updatedDate, String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        setAirportName(airportName);
        setCode(code);
        setLocation(location);
    }


    public String getAirportName() {
        return airportName;
    }
    public String getCode() {
        return code;
    }
    public String getLocation() {
        return location;
    }


    public void setAirportName(String airportName) {
        if (airportName == null || airportName.trim().isEmpty()) {
            System.out.println("Airport name cannot be empty.");
        }
        this.airportName = airportName;
    }
    public void setCode(String code) {
        if (code == null || !code.matches("^[A-Z]{3}$")) {
            System.out.println("Airport code must be 3 uppercase letters.");
        }
        this.code = code;
    }
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            System.out.println("Location cannot be empty.");
        }
        this.location = location;
    }
}
