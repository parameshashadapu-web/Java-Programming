package programming;
public class Singleton {
private static Singleton s;
private Singleton() {
	
}
 public static Singleton getSingleton() {
	 if(s!=null)
		 return s;
	 s=new Singleton();
	 return s;
 }

}
