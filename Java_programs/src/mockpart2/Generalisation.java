package mockpart2;

import java.util.Scanner;

class Qspyders
{
	String name="Qspiders";
	String loc="Dilsukhnagar";
}
class CoreJava extends Qspyders{
	String trainername="pavan";
	String timings="10:00-12:00";
}

class Programming extends Qspyders{
	String trainername="Abbas";
	String timings="12:00-14:00";
}

class Web extends Qspyders{
    String trainername="Rahul";
	String timings="15:00-17:00";
}

 
public class Generalisation {
public static void main(String[] args) {
	boolean flag=true;
	while(flag) {
		System.out.println("welcome to qspyders");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the class that you need to attend 1.java\n 2.programming\n 3.web 4.exit\n");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
		{
		print(new CoreJava());
		}break;
		
		case 2:
		{
		print(new Programming());
		}break;
		
		case 3:
		{
		print(new Web());
		}break;
		
	case 4:
	{
	 flag=false;
	 System.out.println(" chaduvkoo ra p*kaa");
	}break;
	default:{
		System.out.println("invalid input");
	}break;
	}
	}
}
public static void print(Qspyders q) {
	if(q instanceof CoreJava) {
	CoreJava j=(CoreJava)q;
	System.err.println("inst name:"+j.name);
	System.out.println("location"+j.loc);
	System.out.println("trainer name"+j.trainername);
	System.out.println("class timings"+j.timings);
	}
	if(q instanceof Programming) {
		Programming p =(Programming)q;
		System.err.println("inst name:"+p.name);
		System.out.println("location"+p.loc);
		System.out.println("trainer name"+p.trainername);
		System.out.println("class timings"+p.timings);
		}
	if(q instanceof Web) {
		Web w=(Web)q;
		System.err.println("inst name:"+w.name);
		System.out.println("location"+w.loc);
		System.out.println("trainer name"+w.trainername);
		System.out.println("class timings"+w.timings);
		}
}
}
