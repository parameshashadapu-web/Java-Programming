package mockpart2;
public class BeanClass {
private String name;
private int sid;

//setters methods
public void setname(String name) {
	if(name!=null)
	this.name=name;
}
public void setsid(int sid) {
	if(sid!=441)
	this.sid=sid;
}

//getters methods
public String getname() {
	return name;
}

public int getsid() {
	return sid;
}

}
