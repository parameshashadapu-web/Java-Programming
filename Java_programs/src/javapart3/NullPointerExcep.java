package javapart3;
class Demo{
	int age;
}
public class NullPointerExcep {
	public static void main(String[] args) {
		Demo d1=null;
		try {
		System.out.println(d1.age);
		}
		catch(NullPointerException e) {
			System.out.println("handled");
		}
	}

}
