package com.ibm.demo.day1.fundas;
import java.util.Scanner;


public class Lab1Ex2Demo {

    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("enter a number to check the difference");
    	
    	
        int num = sc.nextInt();

        int sumOfNat = Cl.sumOfNaturalNum(num);
        int sumOfSq = Cl.sumOfSquares(num);

        int diff = sumOfSq - sumOfNat;
        System.out.println("Difference is: " + diff);
    }
 
}

class Cl {

   
    static int sumOfNaturalNum(int num) {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        return sum;
    }

    
    static int sumOfSquares(int num) {
        int sumOfSq = 0;
        for (int i = 1; i <= num; i++) {
            sumOfSq += i * i;
        }
        return sumOfSq;
    }
}