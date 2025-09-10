package java8;
@FunctionalInterface
interface Printer{
	void print(String msg);
	}


public class FI {

	public static void main(String[] args) {
		Printer p = msg->System.out.println(msg);
		p.print("Hello from functional Interface!");
		// TODO Auto-generated method stub

	}

}
