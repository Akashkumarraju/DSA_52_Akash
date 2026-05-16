package com.Codegnan.dsa.binarySearch;

import java.util.Arrays;

public class FindRepeatingSameValues {
	public static int[] searchIndex(int arr[], int target) {
		int first = findIndex(arr, target, true);
		int left = findIndex(arr, target, false);
		return new int[] {first, left };
	}

	public static int findIndex(int arr[], int target, boolean isFirst) {
		int left = 0;
		int right = arr.length - 1;
		int index = -1;
		while (left <= right) {
			int mid = (left + right) / 2;
			if (arr[mid] == target) {
				index = mid;
				if (isFirst) {
					right = mid - 1;
				} else {
					left = mid + 1;
				}
			} else if (arr[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return index;
	}

	public static void main(String[] args) {
		int arr[] = { 19, 20, 35, 67,67,67,89,90 };
	int result[]=	searchIndex(arr, 67);
		
	System.out.println(Arrays.toString(result));
	}

}
