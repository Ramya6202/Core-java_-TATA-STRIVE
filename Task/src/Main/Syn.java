package Main;

class SharedResources{
	synchronized void printNumber(int n) {
		for(int i=1;i<=5;i++) {
			System.out.println(n*i);
			try {
				Thread.sleep(500);
				}
			catch(InterruptedException e){
				e.printStackTrace();
			}
			}
		}
}
	class Mythread extends Thread{
		SharedResources resources ;
		int number;
		Mythread(SharedResources resources,int number){
			this.resources = resources;
			this.number = number;
		}
		public void run() {
			resources.printNumber(number);
		}
	}
	public class Syn {
		public static void main(String[] args) {
			SharedResources resources = new SharedResources();
			Mythread t1 = new Mythread(resources,2);
			Mythread t2 = new Mythread(resources,3);
			t1.start();
			t2.start();
			}
		}


