package _27944.q6;

import java.util.Date;

public final class Payslip extends Payroll { // 'final' as requested
    private String payslipNumber;
    private Date issueDate;

    public Payslip(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus, double grossSalary, double totalDeductions, double netSalary, String payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        setPayslipNumber(payslipNumber);
        setIssueDate(issueDate);
    }


    public String getPayslipNumber() {
        return payslipNumber;
    }
    public Date getIssueDate() {
        return issueDate;
    }

    public void setPayslipNumber(String payslipNumber) {
        if (payslipNumber == null || payslipNumber.trim().isEmpty()) {
            System.out.println("Payslip number cannot be empty.");
        }
        this.payslipNumber = payslipNumber;
    }
    public void setIssueDate(Date issueDate) {
        if (issueDate == null) {
            System.out.println("Issue date cannot be null.");
        }
        this.issueDate = issueDate;
    }

    /**
     * Method: generatePayslip() = display formatted payslip details.
     * All calculations are done *before* creating this object.
     * This method formats and prints the inherited data.
     */
    public String generatePayslip() {
        // Helper to format currency
        String f = "%,.2f";

        // Calculate Overtime Pay for display
        double overtimePay = getOvertimeHours() * getOvertimeRate();

        return "====================================================\n" +
                "                     PAYSLIP                      \n" +
                "====================================================\n" +
                " Organization: \t" + getOrgName() + " (RSSB: " + getRssbNumber() + ")\n" +
                " Payslip No: \t" + getPayslipNumber() + "\n" +
                " Issue Date: \t" + getIssueDate() + "\n" +
                " Pay Period: \t" + getMonth() + "/" + getYear() + "\n" +
                "----------------------------------------------------\n" +
                " Employee: \t" + getFullName() + " (ID: " + getEmployeeID() + ")\n" +
                " Department: \t" + getDeptName() + "\n" +
                " Position: \t" + getPosition() + "\n" +
                "----------------------------------------------------\n" +
                " EARNINGS & ALLOWANCES   \t\t AMOUNT (RWF) \n" +
                "----------------------------------------------------\n" +
                " Basic Pay: \t\t\t" + String.format(f, getBasicPay()) + "\n" +
                " Transport Allowance: \t" + String.format(f, getTransportAllowance()) + "\n" +
                " Housing Allowance: \t\t" + String.format(f, getHousingAllowance()) + "\n" +
                " Overtime (" + getOvertimeHours() + " hrs): \t" + String.format(f, overtimePay) + "\n" +
                " Bonus: \t\t\t\t" + String.format(f, getBonus()) + "\n" +
                "\n" +
                " **GROSS SALARY:** \t\t\t**" + String.format(f, getGrossSalary()) + "**\n" +
                "----------------------------------------------------\n" +
                " DEDUCTIONS              \t\t AMOUNT (RWF) \n" +
                "----------------------------------------------------\n" +
                " RSSB Contribution (5%): \t" + String.format(f, getRssbContribution()) + "\n" +
                " PAYE Tax: \t\t\t" + String.format(f, getPayeTax()) + "\n" +
                " Loan Deduction: \t\t" + String.format(f, getLoanDeduction()) + "\n" +
                "\n" +
                " **TOTAL DEDUCTIONS:** \t\t**" + String.format(f, getTotalDeductions()) + "**\n" +
                "====================================================\n" +
                " **NET SALARY (Take Home):** \t**" + String.format(f, getNetSalary()) + "**\n" +
                "====================================================\n";
    }
}
