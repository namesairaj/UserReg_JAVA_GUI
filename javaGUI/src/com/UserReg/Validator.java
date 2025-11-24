package com.UserReg;

public class Validator {

    public static boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static String validate(String f, String m, String l,
                                  String email, String address) {

        if (isEmpty(f) || isEmpty(m) || isEmpty(l) || isEmpty(email) || isEmpty(address)) {
            return "All required fields (*) must be filled.";
        }

        if (!email.contains("@") || !email.contains(".")) {
            return "Invalid email format.";
        }

        return "OK";
    }
}

