package com.ibm.demo.day1.fundas;
//LabOptional1
import java.util.Scanner;

public class SumOfCubes {
    
    
    static int sumOfCubes(int num) {
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum += digit * digit * digit;
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an n-digit number: ");
        int n = sc.nextInt();

        int result = sumOfCubes(n);
        System.out.println("Sum of cubes of digits: " + result);
        
        sc.close();
    }
}
