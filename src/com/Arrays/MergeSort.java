package com.Arrays;

public class MergeSort {

	static void divide(int arr[]) {

		if (arr.length == 1) {
			return;
		}

		int left[] = new int[arr.length / 2];
		int right[] = new int[arr.length - left.length];

		for (int i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}

		for (int i = 0; i < right.length; i++) {
			right[i] = arr[left.length + i];
		}

		divide(left);
		divide(right);

		mergeSort(left, right, arr);
	}

	static void mergeSort(int l[], int r[], int arr[]) {

		int i = 0, j = 0, k = 0;

		while (i < l.length && j < r.length) {

			if (l[i] < r[j]) {
				arr[k++] = l[i++];
			} else {
				arr[k++] = r[j++];
			}
		}

		while (i < l.length) {
			arr[k++] = l[i++];
		}

		while (j < r.length) {
			arr[k++] = r[j++];
		}
	}

	public static void main(String[] args) {

		int arr[] = { 5, 2, 8, 1, 3 };

		divide(arr);

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
