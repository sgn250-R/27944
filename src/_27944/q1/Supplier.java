package _27944.q1;

public class Supplier extends Category{
    private String supplierName;
    private String supplierEmail;
    private int supplierPhone;


    public Supplier(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, int supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }



    public String getSupplierName() {
        return supplierName;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierEmail() {
        return supplierEmail;
    }
    public void setSupplierEmail(String supplierEmail) {
        this.supplierEmail = supplierEmail;
    }

    public int getSupplierPhone() {
        return supplierPhone;
    }
    public void setSupplierPhone(int supplierPhone) {
        this.supplierPhone = supplierPhone;
    }
}
