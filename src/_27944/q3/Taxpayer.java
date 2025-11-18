package _27944.q3;

import java.util.Date;

public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        setTin(tin);
        setTaxpayerName(taxpayerName);
        setAddress(address);
    }


    public String getTin() {
        return tin;
    }
    public void setTin(String tin) {
        if (tin == null || !tin.matches("^\\d{9}$")) {
            System.out.println("TIN must be exactly 9 digits.");
        }
        this.tin = tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }
    public void setTaxpayerName(String taxpayerName) {
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) {
            System.out.println("Taxpayer name cannot be empty.");
        }
        this.taxpayerName = taxpayerName;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            System.out.println("Address cannot be empty.");
        }
        this.address = address;
    }
}
