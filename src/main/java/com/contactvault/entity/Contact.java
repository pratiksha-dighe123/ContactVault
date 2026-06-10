package com.contactvault.entity;

public class Contact {

    private int id;
    private int userId;
    private String name;
    private String phone;
    private String altPhone;
    private String email;
    private String address;
    private String category;

    public Contact() {
    }

    public Contact(int userId, String name, String phone,
                   String altPhone, String email,
                   String address, String category) {

        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.altPhone = altPhone;
        this.email = email;
        this.address = address;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAltPhone() {
        return altPhone;
    }

    public void setAltPhone(String altPhone) {
        this.altPhone = altPhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}