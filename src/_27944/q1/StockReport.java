package _27944.q1;

public class StockReport extends Inventory{
    private String reportDate;
    private String remarks;


    public StockReport(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, int supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, String purchaseDate, int purchaseQuantity, String supplierName1, String saleDate, int soldQuantity, String customerName, int totalItems, double stockValue, String reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchaseQuantity, supplierName1, saleDate, soldQuantity, customerName, totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }



    public String getReportDate() {
        return reportDate;
    }
    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


    public String generateReport() {
        String report = "---STOCK REPORT ---\n" +
                "Product: " + getProductName()  + "\n" +
                "Warehouse: " + getWarehouseName() + "\n" +
                "Category: " + getCategoryName() + "\n" +
                "TRANSACTION SUMMARY" + "\n" +
                "Last Purchase Qty: " + getPurchaseQuantity() + "\n" +
                "Last Sale Qty: " + getSoldQuantity() + "\n" +
                "\n --- INVENTORY STATUS ---\n" +
                "Current Items in Stock: " + getTotalItems() + "\n" +
                "Total Stock Value: " + String.format("%.2f", getStockValue()) + " Rwf" + "\n" +
                "Reorder Level: " + getReorderLevel() + "\n" +
                "Remarks: " + getRemarks() ;
        return report;
    }
}

