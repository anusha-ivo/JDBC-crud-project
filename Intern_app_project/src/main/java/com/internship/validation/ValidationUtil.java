package com.internship.validation;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]{3,}");
    }

    public static boolean isValidExperience(int exp) {
        return exp >= 0 && exp <= 50;
    }

    public static boolean isValidResume(String resume) {
        return resume != null && resume.endsWith(".pdf");
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
