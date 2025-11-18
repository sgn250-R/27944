package _27944.q3;

import java.util.Date;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, Date createdDate, Date updatedDate, String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }


    public String getAuthorityName() {
        return authorityName;
    }
    public void setAuthorityName(String authorityName) {
        if (authorityName == null || authorityName.trim().isEmpty()) {
            System.out.println("Authority name cannot be empty.");
        }
        this.authorityName = authorityName;
    }

    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        if (region == null || region.trim().isEmpty()) {
            System.out.println("Region cannot be empty.");
        }
        this.region = region;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
        }
        this.email = email;
    }
}
