package dsa_pratice;

public class DistanceBetween2ele {
public static void main(String[] args) {

	int nums[]= {1,1,1,1,1,1,1};
	int target=1;
	int start=0;
	int ans=0;	
	int a=0;
	int maxdiff=Integer.MAX_VALUE;
	
	
	for (int i = 0; i < nums.length; i++) {
	   if(nums[i]==target) {
		   a=i;
		   ans=Math.abs((start-a));
		   maxdiff=Math.min(maxdiff, ans);
		//   System.out.println(ans);
	   }	
	}
	System.out.println(maxdiff);
}
}