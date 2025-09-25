package com.mr360.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] number = new int[5];
        System.out.println("Enter the array elements");
        for (int i=0 ; i<number.length; i++)
        {
            number[i] = sc.nextInt();

        }
        int[] res = takearry(number);
        System.out.println(Arrays.toString(res));

    }
    public static int[] takearry(int[] number) {
        for (int i = 0; i < number.length; i++) {
            number[i] = number[i] * 10;
        }

        return number;
    }
}
