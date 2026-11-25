package com.rotem.myfoodbridge.model;

public class BusinessUser extends User {
    private String businessName;
    private String businessType;
    private double totalKgDonated;

    public BusinessUser() {
        this.role = ROLE_BUSINESS;
    }

    public BusinessUser(String userId, String fullName, String email, String phoneNumber,
                        LocationPoint location, String businessName, String businessType) {
        super(userId, fullName, email, phoneNumber, ROLE_BUSINESS, location);
        this.businessName = businessName;
        this.businessType = businessType;
        this.totalKgDonated = 0.0;
    }

    public void addDonatedWeight(double kg) {
        this.totalKgDonated += kg;
    }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getBusinessType() { return businessType; }
    public void setBusinessType(String businessType) { this.businessType = businessType; }

    public double getTotalKgDonated() { return totalKgDonated; }

    @Override
    public String toString() {
        return "BusinessUser{" +
                "businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", totalKgDonated=" + totalKgDonated +
                '}';
    }
}
