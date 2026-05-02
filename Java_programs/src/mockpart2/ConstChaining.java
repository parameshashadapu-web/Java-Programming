package mockpart2;

public class ConstChaining {
	String brand;
	String color;
	double price;

	ConstChaining(String brand, double price){
		this.brand=brand;
		this.price=price;

	}

	ConstChaining(String brand,double price,String color){
		this(brand, price);
	    this.color=color;
	}
	
	public void display() {
		if(price!=0.0)
			System.out.println("Price:"+price);
		if(color!=null)
			System.out.println("Color:"+color);
		if(brand!=null)
			System.out.println("brand:"+brand);
		System.out.println("-------------------");
	}
    public static void main(String[] args)
    {

    	ConstChaining c=new ConstChaining("hp",70000);
    	c.display();
    	ConstChaining c1=new ConstChaining("DELL",70000,"black");
	    c1.display();
    }
}