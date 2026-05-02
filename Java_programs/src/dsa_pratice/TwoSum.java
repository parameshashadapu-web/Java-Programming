package dsa_pratice;

public class TwoSum {

	public static void main(String[] args) {
		
		//
		
		int nums[]= {3,2,3};
		int res[]=new int[2];
		int target=6;
		int a=0;
		int b=0;
		
		for (int i = 0; i < nums.length; i++) {
			
			for (int j = i; j < nums.length-1; j++) {
				
				if(nums[i]+nums[j+1]==target)
				{
					a=i;
				    b=j+1;
				    
				}
			}
			
		}
		
		res[0]=a;
		res[1]=b;
		for (int i = 0; i < res.length; i++) {
			System.out.println(res[i]);
		}
		
		
	}
	
}
