package mockpart2;
public class Bag extends Pen {
	String name;
	String clr;
	Bag(String name,String clr, String color,int num,String brand){
		super(color,num,brand);
		this.name=name;
		this.clr=clr;
	}
	
	public void diplay() {
		System.out.println(name);
		System.out.println(color);
	}

}
