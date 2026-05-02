package mockpart2;
class Super
{
	int a=10;
	public char[] b;
}

class Son extends Super{
	int b=20;
}
class Daughter extends Super{
	int c=30;
}


public class InstanceOf {
	public static void main(String[] args) {
	Super s1=new Son();
     Son c1=(Son)s1;
     Daughter d=new Daughter();

   System.err.println(s1 instanceof Super);
   System.out.println(s1 instanceof Son);
   System.out.println(s1 instanceof Daughter);
}
}