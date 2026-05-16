package com.DSA;

import java.util.Arrays;

public class PanCake {
	public static void flip(int arr[], int end) {
		int start=0;
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		System.out.println("After Reverse:"+Arrays.toString(arr));
	}
	public static int findMax(int arr[], int n) {
		int maxInd=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>maxInd) {
				maxInd=i;
			}
		}
		return maxInd;
	}
	public static void pansortLogic(int arr[]) {
		int n=arr.length;
		for(int curentSize=n;curentSize>1;curentSize--) {
			int maxIndex=findMax(arr,curentSize);
			System.out.println("curent size:"+curentSize);
			System.out.println("\n maximum ele index:"+maxIndex);
			if(maxIndex!=0) {
				flip(arr,maxIndex);	
			}
			flip(arr,curentSize-1);
		}
	}
	public static void main(String args[]) {
		int arr[]= {3,6,8,9,7,5,4};
		System.out.println("Before Sort:"+Arrays.toString(arr));
		pansortLogic(arr);
		System.out.println("After sort:"+ Arrays.toString(arr));
	}
    
}