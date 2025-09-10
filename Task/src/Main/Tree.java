package Main;

import java.util.TreeMap;
public class Tree {

	public static void main(String[] args) {
		TreeMap<String,Integer> fruits=new TreeMap<>();
		fruits.put("Apple",2);
		fruits.put("Mango",5);
		fruits.put("Orange",3);
		System.out.println("Mango count"+fruits.get("Mango"));
		System.out.println("Sorted Keys : "+fruits.keyset());
	}
}

