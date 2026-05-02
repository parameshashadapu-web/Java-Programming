package programming;
public class SinglratonDriver {
public static void main(String[] args) {
	Singleton s=Singleton.getSingleton();
	Singleton s1=Singleton.getSingleton();
	Singleton s2=Singleton.getSingleton();
	System.out.println(s);
	System.out.println(s1);
	System.err.println(s2);
	
}
}
