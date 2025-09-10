package Main;

import java.io.File;
import java.io.IOException;



public class Create {
	public static void main(String[] args) {
		try {
			File myobj = new File("C:\\Users\\ACT-C5-14\\eclipse-workspace\\Task\\filename.txt");
			if(myobj.createNewFile()) {
				System.out.println("file already exists");
				System.out.println("Absolute path:"+myobj.getAbsoluteFile());
			}
		}
		catch(IOException e){
			System.out.println("An error occured.");
			e.printStackTrace();
			
		}
		
	}

}
