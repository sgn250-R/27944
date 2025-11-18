package _27944.q2;

import java.util.Date;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears);
        setCrewName(crewName);
        setRole(role);
        setShift(shift);
    }

    // Getters
    public String getCrewName() {
        return crewName;
    }
    public String getRole() {
        return role;
    }
    public String getShift() {
        return shift;
    }

    // Setters with Validation
    public void setCrewName(String crewName) {
        if (crewName == null || crewName.trim().isEmpty()) {
            System.out.println("Crew name cannot be empty.");
        }
        this.crewName = crewName;
    }

    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            System.out.println("Role cannot be empty.");
        }
        this.role = role;
    }

    public void setShift(String shift) {
        if (shift == null || (!shift.equalsIgnoreCase("Day") && !shift.equalsIgnoreCase("Night"))) {
            System.out.println("Shift must be 'Day' or 'Night'.");
        }
        this.shift = shift;
    }
}
