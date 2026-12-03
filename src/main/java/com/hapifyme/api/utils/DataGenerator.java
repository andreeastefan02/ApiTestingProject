package com.hapifyme.api.utils;

import java.util.UUID;

public class DataGenerator {

    private DataGenerator() {

    }

    public static String generateEmail() {
        return "test_" + UUID.randomUUID().toString()
                .substring(0, 8) + "@example.com";
    }

    public static String generatePassword() {
        return "Test@" + UUID.randomUUID()
                .toString().substring(0, 8) + "A1";
    }

    public static String generateFirstName() {
        return "TestFirst";
    }

    public static String generateLastName() {
        return "TestLast";
    }
}
