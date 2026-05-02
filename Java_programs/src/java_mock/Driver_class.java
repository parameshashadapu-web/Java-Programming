package java_mock;
public class Driver_class {
public static void main(String[] args) {
	Emp e=new Emp("Allen", 101, 40000.00);
	Emp e1=new Emp("king", 101, 40000.00);
	System.out.println("equals method");
	System.out.println(e.equals(e1));
	System.out.println(e.hashCode());
    System.out.println(e1.hashCode());
}

}

