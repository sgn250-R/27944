package _27944.q3;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date now = new Date();

        String authorityName = "Rwanda Revenue Authority";
        String region = "Kigali";
        String authorityEmail = "contact@rra.gov";
        String categoryName = "Standard Income";
        double taxRate = 0.18;
        String taxCode = "VAT";

        String taxpayerTIN = "987654321";
        String taxpayerName = "Kamana";
        String address = "kamana@gmail.com";

        String employerName = "Kamana Trading Ltd";
        String employerTIN = "123456789";
        String employerContact = "0781480387";


        System.out.println("ID:27944 3. TAX ADMINISTRATION SYSTEM ---");
        System.out.println("Tax Rate: " + (taxRate * 100) + "% \n");

        System.out.print("Enter Employee Full Name: ");
        String employeeName = scanner.nextLine();

        System.out.print("Enter Employee TIN (9 digits): ");
        String employeeTIN = scanner.nextLine();

        System.out.print("Enter Monthly Salary (Must be > 0): ");
        double salary = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Declaration Month (e.g., Nov 2025): ");
        String declarationMonth = scanner.nextLine();

        // --- Part 3: Calculate Assessment and Tax ---
        double taxCredits = 100.00; // Sample tax credit amount

        // Assessed Tax is the base tax without credits/deductions
        double assessedTax = salary * taxRate;

        // Create the Tax Record object with placeholder tax values
        TaxRecord taxRecord = new TaxRecord(1, now, now, authorityName, region, authorityEmail, categoryName, taxRate, taxCode, taxpayerTIN, taxpayerName, address, employerName, employerTIN, employerContact, employeeName, salary, employeeTIN, declarationMonth, salary, now, assessedTax, now, 0.0, "RCPT" + System.currentTimeMillis(), 0.0);

        // Calculate final payable tax using the required method
        double finalPayableTax = taxRecord.computeTax(taxCredits);

        // Update the Payment and TaxRecord fields with the final amount
        taxRecord.setPaymentAmount(finalPayableTax);
        taxRecord.setTotalTax(finalPayableTax);


        System.out.println("\nTax Calculation Complete!\n");

        System.out.println("TAX RECORD CONFIRMED" );
        System.out.println("--------------------");
        System.out.println(" Employee: " + taxRecord.getEmployeeName() + "(TIN: " + taxRecord.getEmployeeTIN() + ")" );
        System.out.println(" Employer: " + taxRecord.getEmployerName());
        System.out.println(" Tax Category: " + taxRecord.getCategoryName() + " (" + String.format("%.2f", taxRecord.getRate() * 100) + " %)" );
        System.out.println(" Declaration Month: " + taxRecord.getDeclarationMonth());
        System.out.println(" Assessed Tax: " + String.format("%.2f", taxRecord.getAssessedTax()) + " Rwf" );
        System.out.println(" Total Tax Paid: " + String.format("%.2f", taxRecord.getTotalTax()) + " Rwf" );
        System.out.println(" Receipt No: " + taxRecord.getReceiptNo() + "\n" );



        System.out.println("--- TAX SUMMARY ---");
        System.out.println(" Gross Salary: " + String.format("%.2f", taxRecord.getSalary()) + " Rwf");
        System.out.println(" Base Tax (" + ( taxRate * 100) + "%): " + String.format("%.2f", assessedTax) + " Rwf");
        System.out.println(" Tax Credits: " + String.format("%.2f", taxCredits) + " Rwf");
        System.out.println(" Final Payable Tax: " + String.format("%.2f", finalPayableTax) + " Rwf");

        scanner.close();
    }
}
