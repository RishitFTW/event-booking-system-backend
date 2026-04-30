package com.eventbooking.utils;

import com.eventbooking.constants.AppConstants;

import java.util.regex.Pattern;

public class AppUtils {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private AppUtils() {}

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidInteger(int value){ return value > 0; }

    public static boolean isValidPassword(String password) {
        return password != null &&
                password.length() >= AppConstants.MIN_PASSWORD_LENGTH;
    }

}