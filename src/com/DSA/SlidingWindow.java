
package com.DSA;

import java.util.Scanner;

public class SlidingWindow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {10,20,30,40,50,60,70};

        System.out.println("Enter no of days:");
        int days = sc.nextInt();

        int windowsum = 0;

        for(int i=0; i<days; i++) {
            windowsum = windowsum + arr[i];
        }

        System.out.println("First days sum: " + windowsum);

        for(int i=1; i<=arr.length-days; i++) {

            windowsum = windowsum - arr[i-1];

            windowsum = windowsum + arr[i+days-1];

            System.out.println("Window sum: " + windowsum);
        }
    }
}
