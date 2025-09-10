
package Main;
import java.util.LinkedList;

public class Attached {

	public static void main(String[] args) {
		LinkedList<String>list = new LinkedList<>();
		list.add("Hi");
		list.add("Hello");
		list.add("vanakkam");
		list.add("Hola");
		list.add("Annyang");
		System.out.println("The list is:"+list);
		list.add("Bye");
		list.add("see you");
		
		list.add(3,"Swadee");
		System.out.println("The new list is:"+list);
		
		list.remove(2);
		System.out.println("Final LinkedList:"+list);
		
		System.out.println("The Object that is replaced is:"+list.set(1, "saw"));
		// TODO Auto-generated method stub

	}

}
