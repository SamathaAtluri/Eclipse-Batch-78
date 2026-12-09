

package com.java;

public class NextGreatest {

    public static void main(String[] args) {

        int[] arr = {7, 9, 11, 13, 15, 1};
        for (int i = 0; i < arr.length-1; i++) {
            int fg = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    fg = arr[j];
                    arr[j]=0;
                    break;
                }
            }

            System.out.println(fg);
        }
    }
}
