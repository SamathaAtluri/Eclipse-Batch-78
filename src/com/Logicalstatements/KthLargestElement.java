
package com.Logicalstatements;

import java.util.Scanner;

public class KthLargestElement {

    public static void main(String[] args) {

        int[] arr = {4, 5, 7, 1, 3};

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Kth Value:");
        int k = sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        if (k >= 1 && k <= arr.length) {
            System.out.println(arr[k - 1]);
        } else {
            System.out.println("Invalid K value");
        }

     
    }
}
