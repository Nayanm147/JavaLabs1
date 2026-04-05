
package com.ibm.demo.day1.fundas;
import java.util.Scanner;

class Calcu {              
    static int sumOfNaturalNum(int num) {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
            	System.out.println("numbers are:"+i);
                sum += i;
            }
        }
        return sum;
    }
}

public class Lab1Ex1Demo { 
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("enter a number");
        int num = sc.nextInt();
        int result = Calcu.sumOfNaturalNum(num);
        System.out.println("Result is: " + result);
    }
}
