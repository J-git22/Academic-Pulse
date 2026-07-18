package com.academicpulse.util;

public class KNUSTGradingCalculator {
    public static String getGrade(double mark) {
        if (mark >= 70) return "A";
        if (mark >= 60) return "B";
        if (mark >= 50) return "C";
        if (mark >= 40) return "D";
        return "F";
    }

    public static String getRemark(double mark) {
        if (mark >= 70) return "Excellent";
        if (mark >= 60) return "Very Good";
        if (mark >= 50) return "Good";
        if (mark >= 40) return "Pass";
        return "Fail";
    }

    public static boolean isPass(double mark, double passMark) {
        return mark >= passMark;
    }
}
