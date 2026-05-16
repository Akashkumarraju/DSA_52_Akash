package com.Codegnan.dsa.binarySearch;

public class BinarySearch {
	
	public static void main(String[] args) {
		int arr[]= {12,45,67,89,34};
		int target=67;
		int right=arr.length-1;
		int left=0;
		while(left<=right) {
			int mid=(right+left)/2;
			if(arr[mid]==target) {
				System.out.println("Found ele:"+mid);
				return;
			}
			else if(arr[mid]<=left) {
				left=mid+1;
			}
			else {
				right=mid-1;
			}
		}
		return ;
		
	}

}
 