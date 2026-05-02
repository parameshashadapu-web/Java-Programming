package javapart3;
class person{
	String name;
	int age;
	
	public person(String name, int age) {
		
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "person [name=" + name + ", age=" + age + "]";
	}
	
	
	
}
public class NonPremitiveArray {
public static void main(String[] args) {
	person p1=new person("A", 101);
	person p2=new person("B", 102);
	person p3=new person("C", 103);
	person p4=new person("D", 104);
	person p[] = new person[4];
	p[0]=p1;
	p[1]=p2;
	p[2]=p3;
	p[3]=p4;
	for(int i=0;i<p.length;i++)
	{
		System.out.println(p[i]);
	}
	
	
}
}
