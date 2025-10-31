package day2Programming;

import java.util.Arrays;

public class SortingArrayWithoutMethod {
public static void main(String[] args) {
	int arr[]= {3,6,5,4,7,8,1,2,9,0};
	
	for(int i=0;i<arr.length;i++) {
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]>arr[j]) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
	}
	// you can use normal for loop as well
	for (int x : arr) {
		System.out.print(x+" ");
	}
}
}
