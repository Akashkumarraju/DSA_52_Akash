package com.Codegnan.dsa.bubblesort;

import java.util.Arrays;

public class Descendingsort {
	public static void bubble1(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
	}
	public static void main(String[] args) {
		int arr[]= {6,8,2,4,5};
		bubble1(arr);
		System.out.println(Arrays.toString(arr));
	}

}
