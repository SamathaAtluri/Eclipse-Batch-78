package com.java;

public class StockPrices {

	public static void main(String[] args) {
		int arr[] = { 1, 9, 7, 2, 1, 0 };

		int max = 0;
		int buyDay = 0;
		int sellDay = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int r = arr[j] - arr[i];

				if (r > max) {
					max = r;
					buyDay = i + 1;
					sellDay = j + 1;
				}

			}
		}
		System.out.println("Best Buy Day:" + buyDay);
		System.out.println("Best sell Day:" + sellDay);
		System.out.println("Max Amount:" + max);

	}

}
