package javapart3;

public class Shoe  implements Comparable<Shoe>{

	String name;
	int price;
	
	@Override
	public String toString() {
		return "Shoe [name=" + name + ", price=" + price + "]";
	}

	public Shoe(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}
	
	public int compareTo(Shoe o) {
		return this.price-o.price;
	}
	
	
}

