package com.Codegnan.dsa.bubblesort;

import java.util.Arrays;

public class Sect {
	public static void selection(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			int min_index=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min_index]) {
					min_index=j;
				}
			}
			int temp=arr[min_index];
			arr[min_index]=arr[i];
			arr[i]=temp;
		}
	}
	public static void main(String[] args) {
		int arr[]= {78,98,34,67,26};
		selection(arr);
		System.out.println(Arrays.toString(arr));
		
	}

}
