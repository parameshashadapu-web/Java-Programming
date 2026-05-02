package javapart3;

import java.util.Scanner;

class AgeException extends  RuntimeException{
	String msg;
	public AgeException(String msg) {
		super();
		this.msg=msg;
	}
	
	@Override
	public String getMessage() {
		return msg;
		
	}
}

public class Custom_Excep{
	public static void main(String[] args) {
		
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter age");
	int age=sc.nextInt();
	if(age>=18) {
	System.out.println("eligible for voting");	
	}
	else {
		try 
	    {
		throw new AgeException("not eligible");
	   }
	   catch(AgeException e)
	   {
		 System.out.println(e.msg);  
	   }
	
}
}

}



































/*
class CExcep extends RuntimeException{
	
	CExcep(String msg){
		super(msg);
	}
}
class Exec{
	public static  void display(int age) {
		if(age<18)
		{
			throw new CExcep("age must be 18+ your age:"+age);
		}
		 
		System.out.println("age must be 18+");
		
	}
	
}
	

public class Custom_Excep {
	public static void main(String[] args) {
		Exec.display(12);
	}

}
*/