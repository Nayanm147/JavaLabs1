package com.ibm.demo.day1.fundas;
//Lab1Ex8 
public class CheckNumberIsPowOfTwo {

    public static boolean checkNumber(int n) {
        if (n <= 0) {
            return false;
        }

        while (n != 1) {
            if (n % 2 != 0) {
                return false;
            }
            n = n / 2;
        }

        return true;
    }

    public static void main(String[] args) {
        int number = 8;

        if (checkNumber(number)) {
            System.out.println(number + " is a power of two.");
        } else {
            System.out.println(number + " is not a power of two.");
        }
    }
}
