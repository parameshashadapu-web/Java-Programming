package java_mock;
class Emp {

	String name;
	int id;
	double sal;
	
	public Emp(String name, int id, double sal) {
		super();
		this.name = name;
		this.id = id;
		this.sal = sal;
	}

	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", sal=" + sal + "]";
	}
	
	
	@Override
	public boolean equals(Object o) {
    Emp res=(Emp)o;	
    return this.id==res.id && this.sal==res.sal;
	}
	
	@Override
	public int hashCode() {
		return (int)(id+sal);
		
	} 
	
}
/*
	public class Driver{
		public static void main(String[] args) {
			Emp e=new Emp("Allen", 101, 40000.00);
			Emp e1=new Emp("king", 101, 40000.00);
			System.out.println("vrvhjej");
			System.out.println(e.equals(e1));
		}
	}
*/


