package mockpart2;
public class Mobile {
 int charge;
 String appname;
 Mobile(int charge,String appname){
	 this.appname=appname;
	 this.charge=charge;
 }
 void display()
 {
	 String insta="instagram";
	 String whatsapp="whatsapp";
	 if(charge>20)
	 {
		 if(appname.equals(insta))
			 System.out.println("open instagram");
		 if(appname.equals(whatsapp))
			 System.out.println("open whatsapp");
		 else
			 System.out.println("open any other app");
	 }
 }
}
