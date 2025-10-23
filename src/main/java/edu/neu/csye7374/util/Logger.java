package edu.neu.csye7374.util;

public class Logger {
    // ANSI color codes
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String BLUE = "\u001B[34m";

    public static void info(String msg) {
        System.out.println(BLUE + "[INFO] " + msg + RESET);
    }

    public static void warn(String msg) {
        System.out.println(YELLOW + "[WARN] " + msg + RESET);
    }

    public static void error(String msg) {
        System.out.println(RED + "[ERROR] " + msg + RESET);
    }

    public static void success(String msg) {
        System.out.println(GREEN + "[SUCCESS] " + msg + RESET);
    }
}