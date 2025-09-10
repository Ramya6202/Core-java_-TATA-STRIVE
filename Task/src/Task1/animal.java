package Task1;
import java.util.HashSet;

public class animal {

	public static void main(String[] args) {
		 HashSet<String> animal = new HashSet<String>();
		 animal.add("Dog");
		 animal.add("Cat");
		 animal.add("Lion");
		 animal.add("Cat1");
		 animal.contains("Dog");
		 animal.remove("Cat1");
		 animal.clear();
		 System.out.println(animal);

	}

}
