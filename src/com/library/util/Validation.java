package com.library.util;

public class Validation {
    // 学号校验
    public static boolean validationStudentID(String number) {
        String regex = "\\d{10}";
        return number.matches(regex);
    }

    // ISBN校验
    public static boolean validationISBN(String number) {
        String regex = "\\d{13}";
        return number.matches(regex);
    }
}
