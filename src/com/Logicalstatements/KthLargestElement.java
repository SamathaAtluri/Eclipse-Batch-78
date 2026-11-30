package com.Logicalstatements;

import java.util.Scanner;

public class KthLargestElement {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 7, 1, 3 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Kth Value:");
		int k = sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==k) {
				System.out.println(arr[i]);
			}
		}
	}
}