package com.automationexercise.utils;

import com.automationexercise.model.PaymentCard;
import com.automationexercise.model.User;

import java.time.LocalDate;
import java.util.UUID;

public final class TestDataGenerator {

    private TestDataGenerator() {
    }

    /** A user with a unique email, so every run (and every parallel browser) can register. */
    public static User randomUser() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new User(
                "Tester " + id,
                "tester." + id + "@example.com",
                "Pwd!" + id,
                User.Title.MR,
                LocalDate.of(1990, 5, 15),
                "Test",
                "User",
                "QA Company",
                "1 Main Street",
                "Suite 100",
                "Canada",
                "Ontario",
                "Toronto",
                "M5V 2T6",
                "+14165550100");
    }

    /** Dummy card; the site does not charge or validate it. */
    public static PaymentCard paymentCard(User user) {
        return new PaymentCard(user.firstName() + " " + user.lastName(), "4111111111111111", "311", "12",
                String.valueOf(LocalDate.now().getYear() + 2));
    }
}
