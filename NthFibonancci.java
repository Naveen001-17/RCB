package com.mr360.Array;

import java.util.Scanner;

public class NthFibonancci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numebr");
        int n = sc.nextInt();

        if(n==0){
            System.out.println(n+"th tarm : 0");

        }
        if(n==1){
            System.out.println(n+"th tearm :1");

        }
        else {
            int tarm =1;
            int a= 0;
            int b=1;
            int c=0;
            while(tarm<n) {
                c = a + b;
                tarm++;
                a = b;
                b = c;


            }
            System.out.println(c);
        }
    }
}
