package Main;
class A extends Thread{
	public void run() {
		for(int i=1;i<=5;i++);{
			System.out.println("\tfrom ThreadA:i="+7);
		}
		System.out.println("Exitfrom A");
	}
}
class B extends Thread{
	public void run() {
		for(int j=1;j<=6;j++);{
			System.out.println("\tfrom ThreadB:j="+1);
		}
		System.out.println("Exitfrom B");
	}
}
class C extends Thread{
	public void run() {
		for(int k=1;k<=5;k++);{
			System.out.println("\tfrom ThreadC:"+5);
		}
		System.out.println("Exitfrom c");
	}
}
public class Threads {
	

	public static void main(String[] args) {
		new A().start();
		new B().start();
		new C().start();
		// TODO Auto-generated method stub

	}

}
