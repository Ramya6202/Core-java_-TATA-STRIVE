package Main;

public class handle {

	public static void main(String[] args) {
		try {
			int divideByZero=5/0;
			System.out.println("Restofcodeintryblock");
		}
		catch(ArithmeticException e) {
			System.out.println("ArithmeticException =>"+e.getMessage());
		}
		}
		// TODO Auto-generated method stub

	}


