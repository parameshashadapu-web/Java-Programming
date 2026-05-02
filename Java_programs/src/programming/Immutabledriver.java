package programming;
public class Immutabledriver {
public static void main(String[] args) 
{

	Immutable i=new Immutable(101, "uuhdh");
//	i.sid=109;
//	System.out.println(i.sid);
//	System.out.println(i);
	
	System.out.println(i.getSid());
	System.err.println(i);
}
}
