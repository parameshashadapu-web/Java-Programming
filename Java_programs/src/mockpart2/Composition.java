package mockpart2;
public class Composition {
public static void main(String[] args) {
	Person p1=new Person("param", 22, 60, "instam");
	System.out.println(p1.name);
	System.out.println(p1.age);
	System.out.println(p1.m.appname);
	p1.m.display();
}
}
