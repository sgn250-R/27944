package _27944.q3;

import java.util.Date;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        setCategoryName(categoryName);
        setRate(rate);
        setCode(code);
    }


    public String getCategoryName() {
        return categoryName;
    }
    public void setCategoryName(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            System.out.println("Category name cannot be empty.");
        }
        this.categoryName = categoryName;
    }

    public double getRate() {
        return rate;
    }
    public void setRate(double rate) {
        if (rate <= 0) {
            System.out.println("Tax rate must be greater than 0.");
        }
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            System.out.println("Category code must be at least 3 characters long.");
        }
        this.code = code;
    }
}
