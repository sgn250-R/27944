package _27944.q1;

public class Product extends Supplier{
    private String productName;
    private double unitPrice;
    private int stockLimit;


    public Product(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, int supplierPhone, String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }




    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getStockLimit() {
        return stockLimit;
    }
    public void setStockLimit(int stockLimit) {
        this.stockLimit = stockLimit;
    }
}
