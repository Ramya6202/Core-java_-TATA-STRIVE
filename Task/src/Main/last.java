package Main;

import java.util.PriorityQueue;
public class last {

	public static void main(String[] args) {
		PriorityQueue <String>q = new PriorityQueue <>();
		q.offer("Task1");
		q.offer("Task2");
		q.offer("Task3");
		q.peek();
		System.out.println(q.peek());
		System.out.println("Higest Priority:"+q.poll());
		
		// TODO Auto-generated method stub

	}

}
