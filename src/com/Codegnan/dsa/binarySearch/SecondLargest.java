package com.Codegnan.dsa.binarySearch;

public class SecondLargest {
	public static int sLargest(int arr[]) {
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MAX_VALUE;
		for(int value:arr) {
			if(value>largest) {
				secondLargest=largest;
				largest=value;
			}
			else {
				if(value>secondLargest && value!=largest)
				{
					secondLargest=value;
				}
			}
			
		}
		return secondLargest;
		
	}
	public static void main(String[] args) {
		int arr[]= {34,56,78,12,54};
		System.out.println(SecondLargest.sLargest(arr));
	}

}
