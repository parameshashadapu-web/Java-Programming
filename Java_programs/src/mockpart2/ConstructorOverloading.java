package mockpart2;
class ConstructorOverloading {
	ConstructorOverloading(){
		System.out.println("constructor-1");
	}
	ConstructorOverloading(int a){
		System.out.println("constructor-2   "+a);
	}
	ConstructorOverloading(int a,double b){
		System.out.println("constructor-2     "+a+b);
	}

 public static void main(String[] args) {
	 ConstructorOverloading c= new ConstructorOverloading();
	 ConstructorOverloading c1= new ConstructorOverloading(2);
	 ConstructorOverloading c2= new ConstructorOverloading(0,3);
}
	
}


















