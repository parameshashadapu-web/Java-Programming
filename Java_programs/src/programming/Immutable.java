package programming;
public class Immutable {
	private final int  sid;
	private final String name;
	public Immutable(int sid, String name) {
	
		this.sid = sid;
		this.name = name;
	}
	
	
	public int getSid() {
		//sid=109;
		return sid;
	}
	
	
	public String getName() {
		return name;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Immutable [sid=" + sid + ", name=" + name + "]";
	}
	
	

}
