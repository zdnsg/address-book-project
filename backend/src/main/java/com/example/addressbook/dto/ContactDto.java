package com.example.addressbook.dto;

import javax.validation.constraints.NotBlank;

/**
 * 联系人 DTO
 */
public class ContactDto {

    @NotBlank(message = "联系人姓名不能为空")
    private String name;

    @NotBlank(message = "电话号码不能为空")
    private String phoneNumber;

    private String email;
    private String address;

    // --- Getters and Setters ---
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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
}