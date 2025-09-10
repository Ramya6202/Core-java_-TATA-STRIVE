package Main;
import java.util.ArrayList;

public class Array {

	public static void main(String[] args) {
		ArrayList<String>language = new ArrayList<>();
		
		language.add("Java");
		language.add("Python");
		language.add("C++");
		language.add("C");
		language.add("R");
		System.out.println("ArrayList"+language);
		
		String str = language.remove(3);
		System.out.println("Updated ArrayList:"+language);
		System.out.println("Removed element:"+str);
		
		String Str = language.get(2);
		System.out.println("Elements at index :"+Str);
		
		language.set(2, "javascript");
		System.out.println("Modified ArrayList"+language);
		
	}
	
}
	


