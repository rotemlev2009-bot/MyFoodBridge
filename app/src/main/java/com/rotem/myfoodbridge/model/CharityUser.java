package com.rotem.myfoodbridge.model;

public class CharityUser extends User {
    private String organizationName;
    private String operatingHours;
    private int totalPackagesReceived;

    public CharityUser() {
        this.role = ROLE_CHARITY;
    }

    public CharityUser(String userId, String fullName, String email, String phoneNumber,
                       LocationPoint location, String organizationName, String operatingHours) {
        super(userId, fullName, email, phoneNumber, ROLE_CHARITY, location);
        this.organizationName = organizationName;
        this.operatingHours = operatingHours;
        this.totalPackagesReceived = 0;
    }

    public void addReceivedPackages(int packagesCount) {
        this.totalPackagesReceived += packagesCount;
    }

    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }

    public String getOperatingHours() { return operatingHours; }
    public void setOperatingHours(String operatingHours) { this.operatingHours = operatingHours; }

    public int getTotalPackagesReceived() { return totalPackagesReceived; }

    @Override
    public String toString() {
        return "CharityUser{" +
                "organizationName='" + organizationName + '\'' +
                ", operatingHours='" + operatingHours + '\'' +
                ", totalPackagesReceived=" + totalPackagesReceived +
                '}';
    }
}
