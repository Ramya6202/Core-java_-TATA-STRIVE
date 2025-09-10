
class Animals{
	String name;
	int count;
	String food;

public Animals(String name) {
	this.name = name;
	
}

public Animals(String name ,int count) {
	this.name = name;
	this.count = count;
}

	
public Animals(String name,int count,String food) {
	this.name = name;
	this.count = count;
	
	this.food = food;
}
}
 class Overload{

	public static void main(String[] args) {
		Animals X = new Animals("cat");
		Animals Y = new Animals("cat",4);
		Animals Z = new Animals("cat",4,"fish");
		
		System.out.println(X.name );
		System.out.println(Y.name + Y.count);
		System.out.println(Z.name + Z.count + Z.food);
	}
	
}
		

