package Main;
import java.util.Scanner;

public class recursion {

	public static void main(String[] args) {
		Scanner x = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int A = x.nextInt();
		
		System.out.println(sum(A));
	
	}
	public static int sum(int k) {
		if(k>0) {
			return k+sum(k-1);
		}else {
			return 0;
		}
	}

}
