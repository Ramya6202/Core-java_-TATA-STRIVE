package java8;
import java.util.Arrays;
import java.util.List;
public class StreamDemo {

	public static void main(String[] args) {
		List<Integer>nums = Arrays.asList(1,2,3,4,5);
		int sum = nums.stream().filter(n-> !(n%2 ==0)).mapToInt(n->n).sum();
		System.out.println("sum of oddnum:"+sum);
		// TODO Auto-generated method stub

	}

}
