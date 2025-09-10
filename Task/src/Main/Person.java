package Main;

class detail {
	private String name;
	

	public String getName(){
		return name;
	}
	public void setName(String newName) {
		this.name = newName;
	}

}
public class Person{
	public static void main(String[] args) {
		detail myobj = new detail();
		myobj.setName("John");
		System.out.println(myobj.getName());
	}
	
	
}
