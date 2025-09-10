package Main;
import java.util.HashMap;
public class hash {

	public static void main(String[] args) {
		HashMap<String,Integer> fruits=new HashMap<>();
		fruits.put("Apple",2);
		fruits.put("Mango",5);
		fruits.put("Orange",3);
		System.out.println("Mango count"+fruits.get("Mango"));
	}
}
