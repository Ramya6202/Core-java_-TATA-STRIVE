package java8;
interface Calculator{
	int operate(int a,int b);
}

public class Lambda {

	public static void main(String[] args) {
		Calculator add = (a,b)->a+b;
		Calculator divide = (c,d)->c/d;
		System.out.println("Sum :"+add.operate(5, 3));
		System.out.println("Divide :"+divide.operate(10, 5));
		// TODO Auto-generated method stub

	}

}
