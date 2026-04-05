package com.ibm.demo.day1.fundas;
import java.util.*;

public class Lab1Ex3CheckIncreasing {

    public static void main(String[] args) {

//        int number = 134468;
    	System.out.println("enter a number to check:  ");
    	Scanner sc=new Scanner(System.in);
    	int number=sc.nextInt();

        boolean result = checkNumber(number);

        if (result) {
            System.out.println(number + " is an increasing number");
        } else {
            System.out.println(number + " is NOT an increasing number");
        }
    }

    public static boolean checkNumber(int number) {

        int previousDigit = 9;

        while (number > 0) {
            int currentDigit = number % 10;

            if (currentDigit > previousDigit) {
                return false;
            }

            previousDigit = currentDigit;
            number = number / 10;
        }

        return true;
    }
}