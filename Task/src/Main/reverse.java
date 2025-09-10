package Main;
import java.util.Scanner;


public class reverse {

	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter a String :");
		String str = scanner.nextLine();
		String reversed = new StringBuilder(str).reverse().toString();
		System.out.println("Reversed string :"+ reversed);
		if(str.equalsIgnoreCase(reversed)) {
			System.out.println("is a Palindrome");
		}else {
			System.out.println("Not a palindrome");
		
			
		}
		
		
		
		
		

	}

}
