package dsa_pratice;

public class MininumDistanceTuple {

	public static void main(String[] args) {
		
		int nums[]= {1,1,2,3,2,1,2};
		
		int mindis=Integer.MAX_VALUE;
		int i=0;
		int j=i+1;
	
		int ans=0;
		
		for (i = 0; i < nums.length; i++) {
			int sum=0;
			for (j = i+1; j < nums.length; j++) {
				
				if(nums[i]==nums[j])
				{
				  System.out.println(i+" "+j);
				    ans=Math.abs(i-j);
					sum+=ans;
					//System.out.println(sum);
					mindis=Math.min(mindis, sum);
					
				}	
				
			}
			
		}
		System.out.println(mindis);
	}
	
}
