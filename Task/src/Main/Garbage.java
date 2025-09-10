package Main;

public class Garbage {

	public static void main(String[] args) {
		Runtime runtime = Runtime.getRuntime();
		System.out.println("Memory before GC:"+runtime.freeMemory());
		System.gc();
		System.out.println("Memory after GC:"+runtime.freeMemory());
		// TODO Auto-generated method stub

	}

}
