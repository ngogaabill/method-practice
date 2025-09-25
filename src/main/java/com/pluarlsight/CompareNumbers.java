package com.pluarlsight;

public class CompareNumbers {
    public static void main(String[] args) {
        System.out.println(isEven(5));
        System.out.println(isPositive(-5));
    }

    public static boolean isEven(int number) {
        int numberIn = number;
        if (numberIn % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static boolean isPositive(double number) {
        double numberIn = number;
        if (number >= 0) {
            return true;
        } else {
            return false;
        }
    }

}
