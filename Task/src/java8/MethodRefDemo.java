package java8;
import java.util.Arrays;


public class MethodRefDemo {

	public static void main(String[] args) {
		String[]names = {"Alice","Bob","Charlie"};
		Arrays.stream(names).forEach(System.out::println);
		// TODO Auto-generated method stub

	}

}
