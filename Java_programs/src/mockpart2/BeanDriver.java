package mockpart2;
public class BeanDriver {
public static void main(String[] args) {
	BeanClass b=new BeanClass();
	b.setname("param");
	b.setsid(441);
	System.out.println(b.getname());
	System.out.println(b.getsid());
	BeanClass b1=new BeanClass();
	b1.setname("hdsh");
	b1.setsid(440);
	System.out.println(b1.getname());
	System.out.println(b1.getsid());
}
}
