package number_programs;

public class FactNum {
public static void main(String[] args) {
	int num=145;
	int temp=num;
	int sum=0;
	
    while(temp>0) 
    {
    	int digit=temp%10;
    	int fact=1;
    	for(int i=1;i<=digit;i++) 
    	{
    		fact=fact*i;
        }
    	sum+=fact;
    	temp/=10;
    }
    System.out.println(sum);
   if(sum==num)
	   System.out.println("strong num");
}
}
