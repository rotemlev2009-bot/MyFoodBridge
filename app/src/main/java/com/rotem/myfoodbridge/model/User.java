package com.rotem.myfoodbridge.model;



    // מחלקת האב
    public abstract class User {
        // קבועים לתפקידי המשתמשים
        public static final String ROLE_BUSINESS = "BUSINESS";

        public static final String ROLE_CHARITY = "CHARITY";

        protected String userId;
        protected String fullName;
        protected String email;
        protected String phoneNumber;
        protected String role; // שדה טקסט רגיל במקום Enum
        protected LocationPoint location;

        public User() {}

        public User(String userId, String fullName, String email, String phoneNumber, String role, LocationPoint location) {
            this.userId = userId;
            this.fullName = fullName;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.role = role;
            this.location = location;
        }

        // Getters and Setters
        public String getUserId() { return userId; }
        public void setUserId(String userId) { this.userId = userId; }

        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

        public LocationPoint getLocation() { return location; }
        public void setLocation(LocationPoint location) { this.location = location; }

        @Override
        public String toString() {
            return "User{" +
                    "userId='" + userId + '\'' +
                    ", fullName='" + fullName + '\'' +
                    ", email='" + email + '\'' +
                    ", phoneNumber='" + phoneNumber + '\'' +
                    ", role='" + role + '\'' +
                    ", location=" + location +
                    '}';
        }
    }
