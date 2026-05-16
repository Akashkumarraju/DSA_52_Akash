package com.Codegnan.dsa.binarySearch;

public class InsertIntArray {
	public static int searchInsert(int arr[], int target) {
		int low=0;
		int high=arr.length-1;
		while(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==target) {
				System.out.println("Element found:"+mid);
				return mid ;
			}
			else if(arr[mid]<target) {
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		System.out.println("Not Found:"+low);
		return low;
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		
		System.out.println(searchInsert(arr, 4));
	}
	

}
