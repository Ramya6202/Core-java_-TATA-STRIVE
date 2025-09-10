package Main;
import java.util.LinkedList;

public class linked {

	public static void main(String[] args) {
		LinkedList<String>ll = new LinkedList<String>();
		ll.add("A");
		ll.add("B");
		ll.addLast("C");
		ll.addFirst("D");
		ll.add(1,"E");
		System.out.println(ll);
		
		ll.remove("C");
		ll.remove(2);
		ll.removeFirst();
		ll.removeLast();
		System.out.println(ll);
	}

}
