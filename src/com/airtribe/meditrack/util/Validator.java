package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {
    public static void validateNotEmpty(String value, String fieldName) throws InvalidDataException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be empty.");
        }
    }

    public static void validatePositive(double value, String fieldName) throws InvalidDataException {
        if (value <= 0) {
            throw new InvalidDataException(fieldName + " must be greater than zero.");
        }
    }

    public static void validateAge(int age) throws InvalidDataException {
        if (age < 0 || age > 130) {
            throw new InvalidDataException("Invalid age: " + age + ". Must be between 0 and 130.");
        }
    }
}

