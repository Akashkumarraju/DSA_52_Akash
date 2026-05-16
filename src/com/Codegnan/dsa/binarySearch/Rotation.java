package com.Codegnan.dsa.binarySearch;

import java.util.Arrays;

public class Rotation {
	public static void rotationalLeftByK(int arr[] , int k) {
		k=k%arr.length;
		reverse(arr,0,arr.length-1);
		reverse(arr,0,arr.length-k-1);
		reverse(arr,arr.length-k,arr.length-1);
	}
	public static void reverse(int arr[],int start,int end) {
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
	
		}
	}
	public static void main(String[] args) {
		int arr[]= {23,45,65,17,98};
		rotationalLeftByK(arr, 2);
		System.out.println(Arrays.toString(arr));
	}

}
