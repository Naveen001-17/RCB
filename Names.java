package com.mr360.Array;
import java.util.Scanner;
public class Names {
    public static void Names()
    {

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the names ");
       String n = sc.next();
       String[] names= new String[3];
       for (int i = 0 ; i< names.length; i++)
        {
            System.out.println("Enter the names " + (i + 1) + ":");
            names[i] = sc.next();
        }
        System.out.println("names ");
        for (int i = 0; i<3; i++) {
            System.out.println("names" + (i + 1) + ": " + names[i] + " .............");
        }


    }
}
