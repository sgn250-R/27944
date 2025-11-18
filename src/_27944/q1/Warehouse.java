package _27944.q1;

public class Warehouse extends Entity{
    private String warehouseName;
    private String location;
    private int contactNumber;


    public Warehouse(int id, String createdDate, String updatedDate, String warehouseName, String location, int contactNumber) {
        super(id, createdDate, updatedDate);
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }


    public String getWarehouseName() {
        return warehouseName;
    }
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public int getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
    }
}
