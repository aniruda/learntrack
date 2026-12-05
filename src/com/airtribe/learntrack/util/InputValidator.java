package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public final class InputValidator {

    private static final String EMAIL_PATTERN = "^[\\w.+-]+@[\\w-]+\\.[\\w.]+$";

    private InputValidator() {
    }

    public static String requireNonBlank(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_PATTERN);
    }

    public static int parseInt(String value, String fieldName) throws InvalidInputException {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new InvalidInputException(fieldName + " must be a whole number.");
        }
    }

    public static int parsePositiveInt(String value, String fieldName) throws InvalidInputException {
        int number = parseInt(value, fieldName);
        if (number <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than 0.");
        }
        return number;
    }
}
