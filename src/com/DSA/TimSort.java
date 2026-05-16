package com.DSA;

import java.util.Arrays;

public class TimSort {
	  static int RUN = 32;

	    // Insertion Sort
	    static void insertionSort(int[] arr, int left, int right) {

	        for (int i = left + 1; i <= right; i++) {

	            int temp = arr[i];
	            int j = i - 1;

	            while (j >= left && arr[j] > temp) {
	                arr[j + 1] = arr[j];
	                j--;
	            }

	            arr[j + 1] = temp;
	        }
	    }
	    // Merge Function
	    static void merge(int[] arr, int l, int m, int r) {

	        int len1 = m - l + 1;
	        int len2 = r - m;

	        int[] left = new int[len1];
	        int[] right = new int[len2];

	        for (int x = 0; x < len1; x++)
	            left[x] = arr[l + x];

	        for (int x = 0; x < len2; x++)
	            right[x] = arr[m + 1 + x];

	        int i = 0;
	        int j = 0;
	        int k = l;

	        while (i < len1 && j < len2) {

	            if (left[i] <= right[j]) {
	                arr[k] = left[i];
	                i++;
	            } else {
	                arr[k] = right[j];
	                j++;
	            }

	            k++;
	        }
	        while (i < len1) {
	            arr[k] = left[i];
	            k++;
	            i++;
	        }

	        while (j < len2) {
	            arr[k] = right[j];
	            k++;
	            j++;
	        }
	    }

	    // Tim Sort Function
	    static void timSort(int[] arr, int n) {

	        // Sort small arrays using Insertion Sort
	        for (int i = 0; i < n; i += RUN)
	            insertionSort(arr, i, Math.min((i + 31), (n - 1)));

	        // Merge sorted runs
	        for (int size = RUN; size < n; size = 2 * size) {

	            for (int left = 0; left < n; left += 2 * size) {

	                int mid = left + size - 1;
	                int right = Math.min((left + 2 * size - 1), (n - 1));

	                if (mid < right)
	                    merge(arr, left, mid, right);
	            }
	        }
	    }

	    // Main Method
	    public static void main(String[] args) {

	        int[] arr = {5, 21, 7, 23, 19, 10, 3, 2};

	        System.out.println("Before Sorting:");
	        System.out.println(Arrays.toString(arr));

	        timSort(arr, arr.length);

	        System.out.println("After Sorting:");
	        System.out.println(Arrays.toString(arr));
	    }

}
