package _27944.q2;

import java.util.Date;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare);
        setPilotName(pilotName);
        setLicenseNumber(licenseNumber);
        setExperienceYears(experienceYears);
    }


    public String getPilotName() {
        return pilotName;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public int getExperienceYears() {
        return experienceYears;
    }


    public void setPilotName(String pilotName) {
        if (pilotName == null || pilotName.trim().isEmpty()) {
            System.out.println("Pilot name cannot be empty.");
        }
        this.pilotName = pilotName;
    }
    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.println("License number cannot be empty.");
        }
        this.licenseNumber = licenseNumber;
    }
    public void setExperienceYears(int experienceYears) {
        if (experienceYears <= 2) {
            System.out.println("Experience must be 2 years or more.");
        }
        this.experienceYears = experienceYears;
    }
}
