package Main;
import java.util.*;

class Collection{
	String id;
	String description;
	int priority;
	Date deadline;
	
	public Collection(String id,String description,int priority,Date deadline) {
		this.id = id;
		this.description = description;
		this.priority = priority;
		this.deadline = deadline;	
	}
	@Override
	public String toString() {
		return id+":"+description+"(priority:"+priority+")";
	}
	
	public class TaskManager{
		HashMap<String,Collection>taskMap = new HashMap<>();
		TreeMap<Date,Collection>deadlineMap = new TreeMap<>();
		Queue <Collection>CollectionQueue= new LinkedList<>();
		PriorityQueue <Collection>PriorityQueue = new PriorityQueue<>(Comparator.comparing(t -> t.priority));
		
		public void addTask(Collection task) {
			taskMap.put(task.id, task);
			deadlineMap.put(task.deadline, task);
			CollectionQueue.offer(task);
			PriorityQueue.offer(task);
		}
		
		public void processTasks() {
			System.out.println("Processing by arrival:");
			while(!CollectionQueue.isEmpty()) {
				System.out.println(PriorityQueue.poll());
				
			}
			System.out.println("\nProcessing by priority:");
			while(!PriorityQueue.isEmpty()) {
				System.out.println(PriorityQueue.poll());
			
		}

		
	}


	public static void main(String[] args) {
		TaskManager manager = new TaskManager ();
		manager.addTask(new Task("T1","Fix bug",2,new Date(2025,7,9)));
		manager.addTask(new Task("T2","White report",1,new Date(2025,7,8)));
		manager.addTask(new Task("T1"," Team Meeting",3,new Date(2025,7,7)));
		manager.processTasks();
		System.gc();

		
	}
		// TODO Auto-generated method stub

	}

}