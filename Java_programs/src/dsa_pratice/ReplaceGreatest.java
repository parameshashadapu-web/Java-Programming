package dsa_pratice;

import java.util.Iterator;

public class ReplaceGreatest {

	public static void main(String[] args) {
		
		int arr[]= {17,18,5,4,6,1};
		
	
		
		//optimal
		
		int rightmax=-1;
		
		for(int i=arr.length-1;i>=0;i--) {
			int prev=arr[i];
			arr[i]=rightmax;
			rightmax=Math.max(rightmax, prev);
			
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		
		
		
		
		/*
		   for(int i=0;i<arr.length-1;i++){
		         int max=arr[i+1];
		      for(int j=i+1;j<arr.length-1;j++){
		        if(arr[j+1]>max){
		            max=arr[j+1];
		        }
		      }
		          arr[i]=max;
		        
		      }
        arr[arr.length-2]=arr[arr.length-1];
        arr[arr.length-1]=-1;
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		*/
		
		/*
		for (int i = 0; i < arr.length; i++) {
			int max=0;
			for (int j = i+1; j < arr.length; j++) {
				max=Math.max(max, arr[j]);
			}
			arr[i]=max;
		}
		arr[arr.length-1]=-1;
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}*/
		 
		/*
		int[] res = new int[arr.length];
	        res[res.length-1] = -1;
	        int max = arr[arr.length -1];
	        for(int i = arr.length -2; i >= 0 ; i--){
	            res[i] = max;
	            if(arr[i] > max){
	                max = arr[i];
	            }
	        }
	        for (int i = 0; i < res.length; i++) {
				System.out.println(res[i]);
			}
		*/
	}
	
}
