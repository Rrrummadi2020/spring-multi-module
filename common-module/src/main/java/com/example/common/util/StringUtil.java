package com.example.common.util;

public class StringUtil {
    
    public static String capitalize(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }
    
    public static String formatMessage(String message) {
        return "*** " + message + " ***";
    }
}
