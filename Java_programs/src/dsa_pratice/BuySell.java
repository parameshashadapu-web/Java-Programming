package dsa_pratice;

public class BuySell {
public static void main(String[] args) {
	
	int arr[]= {7,1,5,3,6,4};
   /* int ans=0;
    
    for (int i = 0; i < arr.length; i++) {
		
    	for (int j = i+1; j < arr.length; j++) {
		
    		int temp=arr[j]-arr[i];
    		ans=Math.max(ans, temp);
    		}
    		
		}
    	System.out.println(ans);
	}

}
*/
	   int profit=0;
	   int low=arr[0];
       for (int i = 1; i < arr.length-1; i++) {
	
    	   int temp=arr[i]-low;
    	    profit=Math.max(profit, temp);
    	    if(arr[i]<low)
    	    {
    	    	low=arr[i];
    	    }
    	    //System.out.println(profit);
    	   
       }



        System.out.println(profit);

   }
}














/*
int arr1[]=new int[6];
for (int i = 0; i < arr.length; i++) {
	
	int max=arr[i];		
	for (int j = i+1; j < arr.length; j++) 
	{
          
		if(arr[j]>max) {
			max=arr[j];
			
		}			
     }

   arr1[k++]=max-arr[i];
 //  System.out.println(max-arr[i]);
}

int maxi=-1;
  for (int j = 0; j < arr1.length; j++) {
		
		if(arr1[j]>maxi) {
			maxi=arr1[j];
		}
  }
  System.out.println(maxi);
*/