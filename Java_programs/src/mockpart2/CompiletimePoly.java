package mockpart2;
//compile-time polymorphism
public class CompiletimePoly {

public void eat() {
	System.out.println("eat banana");
}
public void eat(String fooditem,String name,String quantity) {
	System.out.println(name+" is eating "+fooditem+" of quantity "+quantity);
	System.out.println("Saripoledhuu enkaa kavalee bhai");
}
public void eat(String name,String quantity) {
	System.out.println(name+"is eating "+quantity+" saying chalaa bagunnadhi biryani");
}
public static void main(String[] args) {
	CompiletimePoly c=new CompiletimePoly();
	c.eat();
	CompiletimePoly c1=new CompiletimePoly();
	c1.eat("Biryani","VeeraReddy","family");		
	CompiletimePoly c2=new CompiletimePoly();
	c2.eat("Sai","fullbiryani");
}

}
