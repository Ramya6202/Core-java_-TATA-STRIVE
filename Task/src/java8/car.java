package java8;
interface Vehicle{
	default void start() {
		System.out.println("Vehcile Started");
	}
	static void stop() {
		System.out.println("Vehcile Stopped");
	}
}

public class car implements Vehicle {

	public static void main(String[] args) {
		new car().start();
		Vehicle.stop(); 
		
		// TODO Auto-gene;rated method stub

	}

}
