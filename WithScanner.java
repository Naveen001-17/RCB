package com.mr360.Array;

import java.util.Scanner;

public class WithScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the A value");
        int a = sc.nextInt();
        System.out.println("Enter the B value");
        int b= sc.nextInt();

        int temp=a;
        a=b;
         b=temp;
        System.out.println("A value is"+a);
        System.out.println("B value is"+b);
    }
}
