package com.automationexercise.model;

import java.time.LocalDate;

public record User(
        String name,
        String email,
        String password,
        Title title,
        LocalDate dateOfBirth,
        String firstName,
        String lastName,
        String company,
        String address,
        String address2,
        String country,
        String state,
        String city,
        String zipcode,
        String mobileNumber) {

    public enum Title {
        MR,
        MRS
    }
}
