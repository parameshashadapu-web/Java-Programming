package dsa_pratice;

public class MaxDiffIncreEle {

	public static void main(String[] args) {
		int arr[]= {7,5,2,1,8};
		
		//optimal
		int maxdiff=-1;
		int minvalue=arr[0];
		for (int i = 1; i < arr.length; i++) 
		{
		 
			if(arr[i]>minvalue)
			{
				maxdiff=Math.max(maxdiff, arr[i]-minvalue);
			}
			
			if(arr[i]<minvalue) {
				minvalue=arr[i];
			}
			
		 }
		   System.out.println(maxdiff);
		}
	  
	}

/*
 * int ans=0;
		for (int i = 0; i < arr.length; i++)
		{
		   	for (int j = i+1; j < arr.length; j++)
		   	{
		   		
		   		int temp=arr[j]-arr[i];
		   		ans=Math.max(ans, temp);
				
			}
		 
			}
			
			System.out.println(ans);
 * */





/*

int temp=(arr[i+1]-arr[i]);
if(temp>ans) ans=temp;
//System.out.println(temp);
*/