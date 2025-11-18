package _27944.q1;

public class Sale extends Purchase{
    private String saleDate;
    private int soldQuantity;
    private String customerName;


    public Sale(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, int supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, String purchaseDate, int purchaseQuantity, String supplierName1, String saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchaseQuantity, supplierName1);
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }



    public String getSaleDate() {
        return saleDate;
    }
    public void setSaleDate(String saleDate) {
        this.saleDate = saleDate;
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }
    public void setSoldQuantity(int soldQuantity) {
        this.soldQuantity = soldQuantity;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
