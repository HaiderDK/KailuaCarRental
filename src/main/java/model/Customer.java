package model;

import java.time.LocalDate;

public class Customer {
    private Integer customerId; // null until auto insert
    private String firstName;
    private String lastName;
    private String address;
    private int zip;
    private String city;
    private String mobilePhone;
    private String phone; // nullable
    private String email; // nullable
    private String driverLicenceNumber;
    private LocalDate driverSinceDate;


    // constructor
    public Customer(Integer customerId, String firstName, String lastName, String address, int zip, String city,
                    String mobilePhone, String phone, String email, String driverLicenceNumber, LocalDate driverSinceDate) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.zip = zip;
        this.city = city;
        this.mobilePhone = mobilePhone;
        this.phone = phone;
        this.email = email;
        this.driverLicenceNumber = driverLicenceNumber;
        this.driverSinceDate = driverSinceDate;
    }


    // getters
    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public int getZip() {
        return zip;
    }

    public String getCity() {
        return city;
    }

    public String getMobilePhone() {
        return mobilePhone;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getDriverLicenceNumber() {
        return driverLicenceNumber;
    }

    public LocalDate getDriverSinceDate() {
        return driverSinceDate;
    }


    @Override
    public String toString() {
        return String.format("#%d %s %s, %s, %d %s, mobile:%s, phone:%s, email:%s, licence:%s, since:%s",
                customerId, firstName, lastName, address, zip, city, mobilePhone,
                phone == null ? "-" : phone,
                email == null ? "-" : email,
                driverLicenceNumber, driverSinceDate);
    }
}
