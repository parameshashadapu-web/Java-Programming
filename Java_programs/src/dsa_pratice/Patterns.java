package dsa_pratice;

public class Patterns {
public static void main(String[] args) {
	
	
	                  /* 
	              	{ 
                          1         
                        2 1 2       
                      3 2 1 2 3     
                    4 3 2 1 2 3 4   
                  5 4 3 2 1 2 3 4 5 

                 	}*/


	                  
   /*
	int num=5;
	for(int i=1;i<=num;i++)
	{
		int n=2;
		for(int j=0;j<2*num-1;j++)
		{
			if(i+j>=num && j-i<num-1)
			{
				if(j<num)
				{
					System.out.print(num-j+" ");
				}
				else
				{
					System.out.print(n++ +" ");
				}
			
			}
			else
			{
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	
	
	*/
	

	
	
	
	
                         /*	{	
                                  1 
                                2 1 
                              3 2 1 
                            4 3 2 1 
                          5 4 3 2 1 

                         	}*/
	
	/*
	int num=6;
	for(int i=1;i<num;i++) 
	{
	    
		for(int j=1;j<=num;j++)
		{
		
			if(i+j>num)
			{
				System.out.print(num-j+1+" ");
			}
			else {
				System.out.print("  ");
			}
			//num=num1
		}
		System.out.println();
		
	}
	*/
	
	
/*	
	1         
	1 2       
	1 2 3     
	1 2 3 4   
	1 2 3 4 5 

*/

	/*
	int num=6;
	for(int i=1;i<=num;i++) {
	
		for(int j=1;j<=num;j++)
		{
			if(i>=j)
				System.out.print(j+" ");
			else
				System.out.print("  ");
		}
		System.out.println();
		
	}
	
	
	*/
	
	
	                      /*{
	                    	      *     
	                    	     * *    
	                    	    *   *   
	                    	   *     *  
	                    	  *       * 
	                    	 *         *
	                    	  *       * 
	                    	   *     *  
	                    	    *   *   
	                    	     * *    
	                    	      *     

	                      }*/
	                      
	                      
/*	
	int num=6;
	for (int i = 1; i < 2*num; i++) {
		
		for (int j = 0; j <2*num-1; j++) {
			
			if(i<num) {
			
			if(i+j==num || j-i==4) {
				System.out.print("*");
			}
			else {
				System.out.print(" ");
			     }
		    }
			else {
				if(i-j==num ||i+j==16) {
					System.out.print("*");
				}
				else
					System.out.print(" ");
			}
		}
		System.out.println();
	}

	
	
	*/
	
	
	
	              /*{
	            	  
	            	 * * * * * * * * * * * 
	            	  *               *   
	            	    *           *     
	            	      *       *       
	            	        *   *         
	            	          *           

	              }*/
	
	
/*	
	int num=6;
	for (int i = 1; i <= num; i++) {
		
		for (int j = 0; j <2*num-1; j++) {
			
			if(i+j==2*num-1 || i==1 || j-i==-1) {
				System.out.print("* ");
			}
			else {
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	*/
	
	
	
	
	
	
	
	
	
	
	
	
	              
	       /*      {
	                   *           
	                 *   *         
	               *       *       
	             *           *     
	           *               *   
	         * * * * * * * * * * * 

	             } */
	
	
	/*
	int num=6;
	for (int i = 1; i <= num; i++) {
		
		for (int j = 0; j <2*num-1; j++) {
			
			if(i+j==num || i==num || j-i==4) {
				System.out.print("* ");
			}
			else {
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	
	
*/
	
	
	                   /*{
	                    	 * * * * * * * * * * * 
	                    	  * * * * * * * * *   
	                    	    * * * * * * *     
	                    	      * * * * *       
	                    	        * * *         
	                    	          *           
	                    	        * * *         
	                    	      * * * * *       
	                    	    * * * * * * *     
	                    	  * * * * * * * * *   
	                    	* * * * * * * * * * * 

	                      }*/
	
	
	/*
	int num=5;
	
	for(int i=1;i<=2*num+1;i++) {
		for(int j=0;j<= 2*num;j++) {
			
			if(i<=num+1) {
				
				if(j-i>=-1 && i+j<2*num+2) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			else {
				
				if(i+j>=2*num+1 && i-j>0) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				
			}
			
		}
		System.out.println();
	}
	
	*/
	
	


/*
	                    
	                          *           
	                        * * *         
	                      * * * * *       
	                    * * * * * * *     
	                  * * * * * * * * *   
	                * * * * * * * * * * * 
	                  * * * * * * * * *   
	                    * * * * * * *     
	                      * * * * *       
	                        * * *         
	                          *          
	*/
	
/*
	int num=5;
	
	for(int i=1;i<=2*num+1;i++) {
		
		for(int j=0; j<=2*num;j++) {
			
		    if(i<=num+1) {
		    	if(i+j>num &&  j-i<num) 
		    	{
		    		System.out.print("* ");
		    	}
		    	else {
		    		System.out.print("  ");
		    	}
		    }
		    else {
		    	   
		    	if(i-j<=num+1  && i+j<17) {
		    		System.out.print("* ");
		    	}
		    	else
		    		System.out.print("  ");
		    }
			
		}
		System.out.println();
	}
	
	*/
/*
 * 	

	*  *  *  *  *  *  *  *  *     
	   *  *  *  *  *  *  *        
	      *  *  *  *  *           
	         *  *  *              
	            *                 
*/	
	
/*	
	int num=3;
	for (int i = 1; i <= num+2; i++) {
		
		for (int j = 0; j <= 3*num; j++) {
			
			if(i+j<10 && j-i> -2)
				System.out.print("*  ");
     		else
				System.out.print("   ");
		}
		System.out.println();
	}
	
*/	
		
	
/*          * * * * * 
        * * * * *   
      * * * * *     
    * * * * *       
  * * * * *         
*/
	
	
/*	
	int num=5;
	
	for(int i=1;i<=num;i++)
	{
		for(int j=0;j<2*num;j++)
		{
			if(i+j>num && i+j<=2*num)
			{
				System.out.print("* ");
			}
			else {
				System.out.print("  ");
			}
		}
		System.out.println();
	}
	
	
*/	
	
	
/*                           
      *         
    * * *       
  * * * * *     
* * * * * * *   

	*/
	

/*
	int num=3;
	for (int i = 0; i <= num+1; i++) {
		
		for (int j = 0; j <= 2*num+1; j++) {
			
			if(i+j>num && j-i<num)
				System.out.print("* ");
			else
				System.out.print("  ");
		}
		System.out.println();
	}
*/
	
	
	
/*
	* * * * * * 
	* * * * * * 
	* * * * * * 
	* * * * * * 
	* * * * * * 
	* * * * * * 
*/

	/*
	for (int i = 0; i < 6; i++) {
		for (int j = 0; j<6; j++) {
		
			System.out.print("*"+" ");
		}
		System.out.println();
	}
	*/
	
	/*
	*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*
	*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*
	*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*
	*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*
*/
	/*
	for(int i=0;i<=3;i++) {
		for(int j=0;j<=20;j++) {
			if(j==20) System.out.print("*");
			else
			System.out.print("*-");
		}
		System.out.println();
	}
	*/
	/*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	*-*-*-*
	/*
	
   */
	/*
	for (int i = 0;i <21; i++) {
		for(int j=0;j<4;j++) {
			if(j!=3)
			System.out.print("*-");
			else
				System.out.print("*");
		}
	   System.out.println();	
	}
	*/
	
	/*
	int n=5;
	for (int i = 0; i <= n; i++) {
	  
		for(int j=0;j<=n;j++) {
			if(i==0 || j==0 || j==n || i==n) 
				System.out.print("*");	
			else
				System.out.print(" ");
		}
		System.out.println();
		
	}
	
	*/
	
	
	
	
	
}
}
