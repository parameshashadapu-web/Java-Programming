package mockpart2;

import java.util.Scanner;

public class Enacpsulation 
{
    private String name="Ashadapu paramesh";
   private String  password="Param@112";
   private long aadhar_no=91789482011l; 
   
   public String getaadhar_no() 
   {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter name");
	   String name=sc.nextLine();
//	System.out.println(nam);
	System.out.println("enter password");
	   String pass=sc.next();
	 //  System.out.println(pass);
	   if(name.equals(name) && pass.equals(password))
	   {
		   return "aadhar num:"+aadhar_no;
	   }
	   return "invalid username or password \n"
	   		+ "please try again"; 
   }
   
}
