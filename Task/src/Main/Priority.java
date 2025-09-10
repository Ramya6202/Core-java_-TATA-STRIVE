package Main;
enum priority1{
	JOY,
	JOYFUL,
	HAPPY
}
public class Priority{
	public static void main(String[] args) {
		priority1 myvar = priority1.HAPPY;
		switch(myvar) {
		case JOY:
			System.out.println("JOY HIGH");
		break;
		case JOYFUL:
			System.out.println("JOYFUL LEVEL");
		break;
		case HAPPY:
			System.out.println("HAPPY");
			break;
		}
	}
}