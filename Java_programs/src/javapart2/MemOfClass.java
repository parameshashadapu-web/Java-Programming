package javapart2;

public class MemOfClass
{
  static int a;  // integer default vales "0"
  static double b;// decimal default values "0.0"
  static char ch;//unique code
  static boolean bo;// false
  static {
	 
	  System.err.println("static intializer");
	  System.err.println("--------------->");
  }
  static void method()
  {
	System.out.println("static method");  
  }
  String str;//null
  public static void main(String[] args) {
	
	//ACCCSESSING THE STATIC VAR IN SAME CLASS
	//DIRECTLY
	System.out.println("ACCCSESSING THE STATIC VAR IN SAME CLASS");
	System.err.println("directly");
	System.out.println(ch+","+b+","+bo);
	System.err.println("---------------------");
	//CLASSNAME
	System.err.println("by clasname");
	System.out.println(MemOfClass.a+"\n"+MemOfClass.bo);
	System.err.println("---------------------");
	
	
	//ACCESING STATIC METHODS IN SAME CLASS
    System.err.println("ACCESING STATIC METHODS IN SAME CLASS");
	method();//directly
	MemOfClass.method();///classname
	System.out.println("----------->");
	//acessing in different class
	
	//*create the object for the class
	Test t1=new Test();
	System.err.println(t1.v);//vara
	t1.m1();
	Test.m1();
	 
	
  }
  }	
	
	class Test{
		static int v;
		double b;
		static {
			System.out.println("accessing static SLI  in diff class");
		}
		static void m1() {
			System.err.println("accesing method in diff class");
		}
	}
	
	class staticmem{
		
	}
	

