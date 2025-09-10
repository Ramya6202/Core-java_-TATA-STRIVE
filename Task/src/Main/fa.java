package Main;
import java.io.*;
class ListofNumbers {
	private int[] list= {5,6,8,9,2};
	public void writelist() {
		PrintWriter Out = null;
		try {
			System.out.println("Entering my Started");
			Out = new PrintWriter(new FileWriter("output file.txt"));
			for(int i=0;i<5;i++) {
				Out.println("Value at: "+i+"="+list[i]);
			}
		}
		catch(Exception e) {
			System.out.println("Exception =>"+e.getMessage());
		}
		finally {
			if(Out !=null) {
				System.out.println("losing PrintWriter");
				Out.close();
			}
			else {
				System.out.println("PrintWriternotopen");                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          
			}
		}
	}
		
}
public class fa{
	public static void main(String[] args) {
		ListofNumbers List=new ListofNumbers ();
		List.writelist();
}
		// TODO Auto-generated method stub

	

}
