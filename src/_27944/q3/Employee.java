package _27944.q3;

import java.util.Date;

public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact, String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact);
        setEmployeeName(employeeName);
        setSalary(salary);
        setEmployeeTIN(employeeTIN);
    }


    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        if (employeeName == null || employeeName.trim().isEmpty()) {
            System.out.println("Employee name cannot be empty.");
        }
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Salary must be greater than 0.");
        }
        this.salary = salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }
    public void setEmployeeTIN(String employeeTIN) {
        if (employeeTIN == null || !employeeTIN.matches("^\\d{9}$")) {
            System.out.println("Employee TIN must be exactly 9 digits.");
        }
        this.employeeTIN = employeeTIN;
    }
}
