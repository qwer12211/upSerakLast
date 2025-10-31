package com.example.pw4.service;

import org.springframework.stereotype.Service;
import java.util.regex.Pattern;

@Service
public class ValidationService {

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final Pattern SPECIAL_CHARS_PATTERN = Pattern.compile("[!@#$%^&*(),.?\":{}|<>]");
    private static final Pattern UPPERCASE_PATTERN = Pattern.compile("[A-Z]");
    private static final Pattern LOWERCASE_PATTERN = Pattern.compile("[a-z]");
    private static final Pattern DIGIT_PATTERN = Pattern.compile("[0-9]");

    public String validatePassword(String password) {
        if (password == null || password.length() < MIN_PASSWORD_LENGTH) {
            return "Пароль должен содержать минимум " + MIN_PASSWORD_LENGTH + " символов";
        }

        if (!UPPERCASE_PATTERN.matcher(password).find()) {
            return "Пароль должен содержать хотя бы одну заглавную букву";
        }

        if (!LOWERCASE_PATTERN.matcher(password).find()) {
            return "Пароль должен содержать хотя бы одну строчную букву";
        }

        if (!DIGIT_PATTERN.matcher(password).find()) {
            return "Пароль должен содержать хотя бы одну цифру";
        }

        if (!SPECIAL_CHARS_PATTERN.matcher(password).find()) {
            return "Пароль должен содержать хотя бы один специальный символ (!@#$%^&*(),.?\":{}|<>)";
        }

        return null; // Пароль валиден
    }
}
