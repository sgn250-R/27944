package _27944.q2;

import java.util.Date;

public class Passenger extends CabinCrew {
    private String passengerName;
    private int age;
    private String gender;

    public Passenger(int id, Date createdDate, Date updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift);
        setPassengerName(passengerName);
        setAge(age);
        setGender(gender);
    }


    public String getPassengerName() {
        return passengerName;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }


    public void setPassengerName(String passengerName) {
        if (passengerName == null || passengerName.trim().isEmpty()) {
            System.out.println("Passenger name cannot be empty.");
        }
        this.passengerName = passengerName;
    }
    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Age must be greater than 0.");
        }
        this.age = age;
    }
    public void setGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            System.out.println("Gender cannot be empty.");
        }
        this.gender = gender;
    }
}
