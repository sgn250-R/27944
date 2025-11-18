package _27944.q3;

import java.util.Date;

public final class TaxRecord extends Payment { // 'final' as requested
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact, String employeeName, double salary, String employeeTIN, String declarationMonth, double totalIncome, Date assessmentDate, double assessedTax, Date paymentDate, double paymentAmount, String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        setReceiptNo(receiptNo);
        setTotalTax(totalTax);
    }


    public String getReceiptNo() {
        return receiptNo;
    }
    public void setReceiptNo(String receiptNo) {
        if (receiptNo == null || receiptNo.trim().isEmpty()) {
            System.out.println("Receipt number cannot be empty.");
        }
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }
    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }


    public double computeTax(double taxCredits) {
        double salary = getSalary();
        double rate = getRate();

        double payableTax = (salary * rate) - taxCredits;

        return (payableTax > 0) ? payableTax : 0;
    }

}
