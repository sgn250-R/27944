package _27944.q1;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String warehouseName = "Masoro Warehouse";
        String location = "Kigali";
        int contactNum = 1234567890;
        String categoryName = "Electronics";
        String categoryCode = "ELEC";
        String supplierName = "Tech";
        String supplierEmail = "tech@gmail.com";
        int supplierPhone = 1112223333;
        String productName = "HP Laptop";
        double unitPrice = 1250.50;
        int stockLimit = 200;
        int initialQuantity = 100;
        int reorderLvl = 20;
        int purchasedQty = 50; 
        String purchaseSupplier = "Eric";

        System.out.println("ID:27944 1.STOCK MANAGEMENT SYSTEM");
        System.out.println("-------------------------");
        System.out.println("Processing item: " + productName);
        System.out.println("Initial Stock: " + initialQuantity);
        System.out.println("A purchase of " + purchasedQty + " items was recorded.\n");


        System.out.print("Enter Customer Name for new sale: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Quantity to Sell: ");
        int soldQuantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Report Remarks: ");
        String remarks = scanner.nextLine();


        int finalTotalItems = initialQuantity + purchasedQty - soldQuantity;
        double finalStockValue = finalTotalItems * unitPrice;


        StockReport report = new StockReport(1, "10/10/25", "20/10/2025", warehouseName, location, contactNum, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, initialQuantity, reorderLvl, "11/11/2025", purchasedQty, purchaseSupplier, "21/11/2025", soldQuantity, customerName, finalTotalItems, finalStockValue, "25/12/2025", remarks);


        String finalReport = report.generateReport();
        System.out.println(finalReport);

        scanner.close();
    }
}