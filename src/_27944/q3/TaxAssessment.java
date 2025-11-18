package _27944.q3;

import java.util.Date;

public class TaxAssessment extends TaxDeclaration {
    private Date assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact, String employeeName, double salary, String employeeTIN, String declarationMonth, double totalIncome, Date assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome);
        setAssessmentDate(assessmentDate);
        setAssessedTax(assessedTax);
    }


    public Date getAssessmentDate() {
        return assessmentDate;
    }
    public void setAssessmentDate(Date assessmentDate) {
        if (assessmentDate == null) {
            System.out.println("Assessment date cannot be null.");
        }
        this.assessmentDate = assessmentDate;
    }

    public double getAssessedTax() {
        return assessedTax;
    }
    public void setAssessedTax(double assessedTax) {
        if (assessedTax < 0) {
            System.out.println("Assessed tax cannot be negative.");
        }
        this.assessedTax = assessedTax;
    }
}
