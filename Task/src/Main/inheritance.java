package Main;
class Animals{
	protected String pet = "cat";
	public void food() {
		System.out.println("Milk" + "Fish");
	}
	public void color() {
		System.out.println("Black" + "White");

	}
	
	
}
class dog extends Animals{
	public String name1 = "Rosy";	
}

class kitty extends dog{
	public String name = "white";
}

public class inheritance {

	public static void main(String[] args) {
		kitty kittyobj = new kitty();
		kittyobj.food();
		kittyobj.color();
		System.out.println(kittyobj.pet +" "+kittyobj.name+" "+kittyobj.name1);

	}

}
