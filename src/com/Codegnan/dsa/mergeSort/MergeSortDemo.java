package com.Codegnan.dsa.mergeSort;

import java.util.Arrays;

public class MergeSortDemo { 
	//merge sort logic for division
	public static void mergeSort(int arr[],int nofElemnts) {
		//Edge case
		if(nofElemnts<2) {
			return;
		}
		
		//find the mid element to partions the array left,right
		int mid=nofElemnts/2;
		int leftArr[]=new int [mid];
		int rightArr[]=new int[nofElemnts-mid];
		
		//fill the element into array
		
		for(int i=0;i<mid;i++) {
			leftArr[i]=arr[i];
		}
		//right Array
		for(int i=mid;i<nofElemnts;i++) {
			rightArr[i-mid]=arr[i];
		}
		
		//apply merge sort on leftarray
		mergeSort(leftArr, mid);
		//apply merge sort on rightarray
		mergeSort(rightArr, nofElemnts-mid);
		//merge all the elements based on the comparision
		merge(arr,leftArr, rightArr,mid,nofElemnts-mid);
	}
	
	private static void merge(int[] arr, int[] leftArr,int rightArr[],int left,int right)
	{
		int i=0,j=0,k=0;
		while(i<left && j<right) {
			if(leftArr[i]<=rightArr[j]) {
				arr[k++]=leftArr[i++];
			}else {
				arr[k++]=rightArr[j++];
			}
		}
		while(i<left) {
			arr[k++]=leftArr[i++];
		}
		while(j<right) {
			arr[k++]=rightArr[j++];
		}
		
	}

	public static void main(String[] args) {
		int arr[]= {7,3,5,9,6,2,1,4};
		mergeSort(arr, 8);
		System.out.println(Arrays.toString(arr));
		
	}
}
