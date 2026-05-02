package dsa_pratice;

import java.util.Arrays;

public class Sortings {
public static void main(String[] args) {
	
	int arr []= {2 , 22 , 9 ,33 , 21 ,43 ,22};
	boolean found=false;
	
	for (int i = 0; i < arr.length; i++) {
		
		for (int j = 0; j < arr.length-i-1; j++) {
			
			if(arr[j]<arr[j+1])
			{
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
				found=true;
			}
			
		}
		if(!found) break;
		
	}
	
	//for (int i = 0; i < arr.length; i++) {
		
		System.out.println(Arrays.toString(arr));
		
//	}
}
}
