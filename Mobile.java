package com.mr360.Array;
import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class Mobile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mobile phones ");
        int n = sc.nextInt();
        int[] mobile =new int[n];
        for (int i = 0 ; i<n ; i++) {
            System.out.println("Enter the mobile values " + (i + 1) + ":");
            mobile[i] = sc.nextInt();
        }
        System.out.println("student marks ");
        for (int i = 0; i < n; i++) {
            System.out.println("Mobiles" + (i + 1) + ": " + mobile[i] + " numbers");
        }
    }
}
