package javapart3;
class Vehicle{
	
}

class Bike extends Vehicle{
	
}

class Car extends Vehicle{
	
}

public class ClassCastExcep {
	public static void main(String[] args) {
		try {
		Vehicle v=new Bike();
		Car c=(Car)v;
		}
		
		catch(ClassCastException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
