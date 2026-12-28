package com.automationexercise.model;

import org.jspecify.annotations.NonNull;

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

    /** Keeps the password out of logs and reports. */
    @Override
    public @NonNull String toString() {
        return "User[name=" + name + ", email=" + email + "]";
    }
}
