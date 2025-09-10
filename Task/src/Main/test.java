package Main;
import java.util.Scanner;


public class test {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a  String :");
		String str = scanner.nextLine().toLowerCase();
		
		int vowelCount = 0;
		System.out.println("vowels in the string :");
		
		for(int i=0;i < str.length();i++){
			char ch=str.charAt(i);
			if(ch=='a'||ch=='e'||ch== 'i'||ch=='o'||ch=='u'){
				System.out.println(ch+"");
				vowelCount++;
			}
		}
		System.out.println("vowelCount"+vowelCount);
		
}
}
		

