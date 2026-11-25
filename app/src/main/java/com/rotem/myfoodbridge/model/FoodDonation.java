package com.rotem.myfoodbridge.model;

public class FoodDonation {
    // קבועים מעודכנים לסטטוס התרומה
    public static final String STATUS_AVAILABLE = "AVAILABLE"; // זמין לעמותות
    public static final String STATUS_CLAIMED = "CLAIMED";     // עמותה שריינה את התרומה
    public static final String STATUS_COMPLETED = "COMPLETED"; // התרומה נמסרה/נאספה בהצלחה
    public static final String STATUS_CANCELLED = "CANCELLED"; // בוטל

    private String donationId;

    // מזהים - רק עסק ועמותה
    private String businessId;
    private String businessName;
    private String charityId;   // נשאר null עד שעמותה משריינת את התרומה
    private String charityName; // שם העמותה ששריינה (נוח לתצוגה אצל בעל העסק)

    // פרטי המזון
    private String foodDescription;
    private int packageCount;
    private double estimatedWeightKg;
    private String imageUrl;

    // מיקום אחד (מיקום העסק התורם להצגה על המפה) וזמנים
    private LocationPoint location;
    private long createdAtTimestamp;
    private long expirationTimestamp;

    // סטטוס
    private String status;

    public FoodDonation() {}

    public FoodDonation(String donationId, String businessId, String businessName,
                        String foodDescription, int packageCount, double estimatedWeightKg,
                        LocationPoint location, long expirationTimestamp) {
        this.donationId = donationId;
        this.businessId = businessId;
        this.businessName = businessName;
        this.foodDescription = foodDescription;
        this.packageCount = packageCount;
        this.estimatedWeightKg = estimatedWeightKg;
        this.location = location;
        this.createdAtTimestamp = System.currentTimeMillis();
        this.expirationTimestamp = expirationTimestamp;
        this.status = STATUS_AVAILABLE;
    }

    // מתודה חדשה: עמותה משריינת לעצמה את התרומה
    public boolean claimByCharity(String charityId, String charityName) {
        if (STATUS_AVAILABLE.equals(this.status)) {
            this.charityId = charityId;
            this.charityName = charityName;
            this.status = STATUS_CLAIMED;
            return true;
        }
        return false; // עמותה אחרת כבר תפסה את התרומה
    }

    // מתודה חדשה: אישור שהתרומה עברה בהצלחה (סיום תהליך)
    public void markAsCompleted() {
        if (STATUS_CLAIMED.equals(this.status)) {
            this.status = STATUS_COMPLETED;
        }
    }

    // Getters and Setters
    public String getDonationId() { return donationId; }
    public void setDonationId(String donationId) { this.donationId = donationId; }

    public String getBusinessId() { return businessId; }
    public String getBusinessName() { return businessName; }
    public String getCharityId() { return charityId; }
    public String getCharityName() { return charityName; }

    public String getFoodDescription() { return foodDescription; }
    public void setFoodDescription(String foodDescription) { this.foodDescription = foodDescription; }

    public int getPackageCount() { return packageCount; }
    public void setPackageCount(int packageCount) { this.packageCount = packageCount; }

    public double getEstimatedWeightKg() { return estimatedWeightKg; }
    public void setEstimatedWeightKg(double estimatedWeightKg) { this.estimatedWeightKg = estimatedWeightKg; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public LocationPoint getLocation() { return location; }
    public void setLocation(LocationPoint location) { this.location = location; }

    public long getCreatedAtTimestamp() { return createdAtTimestamp; }
    public long getExpirationTimestamp() { return expirationTimestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "FoodDonation{" +
                "donationId='" + donationId + '\'' +
                ", businessId='" + businessId + '\'' +
                ", businessName='" + businessName + '\'' +
                ", charityId='" + charityId + '\'' +
                ", charityName='" + charityName + '\'' +
                ", foodDescription='" + foodDescription + '\'' +
                ", packageCount=" + packageCount +
                ", estimatedWeightKg=" + estimatedWeightKg +
                ", imageUrl='" + imageUrl + '\'' +
                ", location=" + location +
                ", createdAtTimestamp=" + createdAtTimestamp +
                ", expirationTimestamp=" + expirationTimestamp +
                ", status='" + status + '\'' +
                '}';
    }
}
