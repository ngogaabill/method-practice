package com.pluarlsight;

public class Format {
    public static void main(String[] args) {

        String userName = formatName("Bob", "Smith");
        System.out.println(userName);
    }

    public static String formatName(String firstName, String lastName) {
        return "\"" + lastName + "\"" + " ," + "\"" + firstName + "\"";
    }
}
