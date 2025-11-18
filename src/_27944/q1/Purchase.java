package _27944.q1;

public class Purchase extends StockItem{
    private String purchaseDate;
    private int purchaseQuantity;
    private String supplierName;


    public Purchase(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, int supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, String purchaseDate, int purchaseQuantity, String supplierName1) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        this.purchaseDate = purchaseDate;
        this.purchaseQuantity = purchaseQuantity;
        this.supplierName = supplierName1;
    }



    public String getPurchaseDate() {
        return purchaseDate;
    }
    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getPurchaseQuantity() {
        return purchaseQuantity;
    }
    public void setPurchaseQuantity(int purchaseQuantity) {
        this.purchaseQuantity = purchaseQuantity;
    }

    @Override
    public String getSupplierName() {
        return supplierName;
    }
    @Override
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
}
