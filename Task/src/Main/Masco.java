package Main;
abstract class Mascro{
	public abstract void animalsound();
	public void Sleep() {
		System.out.println("zzzz");
	}
	
}
 class cat extends  Mascro {
	 public void animalsound(){
		 System.out.println("The cat says : meow meow");
	 }
 
	
}
 public class Masco{

		public static void main(String[] args) {
			cat mycat = new cat();
			mycat.animalsound();
			mycat.Sleep();
		}
 }