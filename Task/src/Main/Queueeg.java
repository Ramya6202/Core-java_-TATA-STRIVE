package Main;
import java.util.LinkedList;
import java.util.Queue;
public class Queueeg {

	public static void main(String[] args) {
		Queue <String>q = new LinkedList<>();
		q.offer("Task1");
		q.offer("Task2");
		q.offer("Task3");
		q.peek();
		System.out.println(q.peek());
		System.out.println("Processing:"+q.poll());
		
		// TODO Auto-generated method stub

	}

}
