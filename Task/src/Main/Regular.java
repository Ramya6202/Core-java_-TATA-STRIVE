package Main;

import java.util.regex.Pattern;

public class Regular {

	public static void main(String[] args) {
		System.out.println(Pattern.matches(".s","ms"));
		System.out.println(Pattern.matches("..s","mass"));
		System.out.println(Pattern.matches(".s","from "));
		System.out.println(Pattern.matches("..s","mas" ));
	}

}
