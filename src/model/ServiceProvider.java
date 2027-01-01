package model;

import java.util.UUID;

public final class ServiceProvider extends User {
    private String businessName;

    public ServiceProvider(UUID id, String name, String email, String businessName) {
        super(id, name, email);
        setBusinessName(businessName);
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = requireText(businessName, "Business name");
    }

    @Override
    public Role getRole() {
        return Role.PROVIDER;
    }
}
