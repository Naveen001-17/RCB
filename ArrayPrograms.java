package com.mr360.Array;
import java.util.Scanner;
public class ArrayPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Students :");
        int n= sc.nextInt();
        int[] marks =new int[n];
        for (int i = 0; i<n; i++)
        {
            System.out.println("Enter marks for student "+(i+1)+":");
            marks[i] = sc.nextInt();

        }
        System.out.println("student marks ");
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i] + " marks");
        }
    }
}
