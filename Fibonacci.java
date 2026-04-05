package com.ibm.demo.day1.fundas;

import java.util.Scanner;

public class Fibonacci {

    // Recursive 
    static int fibRecursive(int n) {
        if (n == 1 || n == 2)
            return 1;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    // Non-recursive 
    static int fibIterative(int n) {
        if (n == 1 || n == 2)
            return 1;

        int a = 1, b = 1, c = 0;
        for (int i = 3; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci (Recursive): " + fibRecursive(n));
        System.out.println("Fibonacci (Non-Recursive): " + fibIterative(n));

        sc.close();
    }
}
