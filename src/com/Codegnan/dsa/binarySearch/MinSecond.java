package com.Codegnan.dsa.binarySearch;

public class MinSecond {
	public static int mSecond(int arr[]) {
		int MinLargest=Integer.MAX_VALUE;
		int MinSmall=Integer.MAX_VALUE;
		
		for(int value:arr) {
			if(value<MinLargest) {
				MinSmall=MinLargest;
				MinLargest=value;	
			}
			else
				if(value<MinSmall && value!=MinLargest){
				MinSmall=value;
			}
		}
		return MinSmall;
	}
	public static void main(String[] args) {
		int arr[]= {12,34,56,87,59};
		System.out.println(MinSecond.mSecond(arr));
	}

}
