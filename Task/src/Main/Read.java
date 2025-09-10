package Main;
import java.util.Scanner;

import java.io.File;
import java.io.FileNotFoundException;
public class Read {
	public static void main(String []args) {
		try{
			File myobj = new File("C:\\Users\\ACT-C5-14\\eclipse-workspace\\Task\\filename.txt");
			Scanner myReader = new Scanner(myobj);
			while(myReader.hasNextLine()) {
				String data = myReader.nextLine();
				System.out.println(data);
			}
			myReader.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("An error Occured");
				e.printStackTrace();
			}
		}
	}

	

