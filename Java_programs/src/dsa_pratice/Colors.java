package dsa_pratice;

public class Colors {
   public static void main(String[] args) {
	   
	int colors []= {1,1,1,6,1,9,1};
    int diff=0;
	int c=colors[0];
	
	for (int i = 1; i < colors.length; i++) {
		if(c!=colors[i]) {
			int d=i-0;
			diff=Math.max(diff, d);
		}
		
	}
	System.out.println(diff);
	
	   
	int diff1=0;
	int c1=colors[colors.length-1];
	for (int i = 0; i < colors.length-1; i++) {
		 if(c1!=colors[i]){
			int d1=colors.length-1 - i;
			diff1=Math.max(diff1, d1);
		}
		
	}
	System.out.println(diff1);
	 int ans=Math.max(diff1, diff);
	 System.out.println(ans);
	
	/*
	int maxdiff=1;
	
	for (int i = 0; i < colors.length; i++) {
		
		for (int j = i+1; j < colors.length; j++) {
			
			if(colors[j]!=colors[i]) {
				int d=j-i;
				
				maxdiff=Math.max(maxdiff, d);
			}
			
			
		}
		
	}
	   
	System.out.println(maxdiff);
	   
	   */
	   
	   
	   
	   
}
}
