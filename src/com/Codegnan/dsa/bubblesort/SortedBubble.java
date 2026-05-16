package com.Codegnan.dsa.bubblesort;

import java.util.Arrays;

public class SortedBubble {
	public static void bubble1(int arr[]) {
		int count=0;
		for(int i=0;i<arr.length-1;i++) {
			boolean swap=false;
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swap=true;
					count++;
				}
			}
			if(!swap) {
				break;
			}
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		int arr[]= {6,8,2,4,5};
		bubble1(arr);
		System.out.println(Arrays.toString(arr));
	}
}


