package com.example.healthmateai.util;

public class CalorieUtils {

    public static int calculateCalories(int age, double weight, double height, String gender, String activityLevel) {
        double bmr;
        if (gender.equalsIgnoreCase("male")) {
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
        } else {
            bmr = 10 * weight + 6.25 * height - 5 * age - 161;
        }

        switch (activityLevel) {
            case "Low": return (int)(bmr * 1.2);
            case "Medium": return (int)(bmr * 1.55);
            case "High": return (int)(bmr * 1.9);
            default: return (int)bmr;
        }
    }
}
