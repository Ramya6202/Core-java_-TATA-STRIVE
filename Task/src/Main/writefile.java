package Main;
import java.io.FileWriter;

import java.io.IOException;


public class writefile {

	public static void main(String[] args) {
		try {
			FileWriter mywriter =new FileWriter("filename.txt");
			mywriter.write("java is easy to learn");
			mywriter.close();
			System.out.println("Successfully wrote");
		}
		catch(IOException e) {
			System.out.println("An error occuried");
			e.printStackTrace();
			
		}

	}

}
