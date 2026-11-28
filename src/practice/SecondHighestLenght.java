package practice;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestLenght {

	public static void main(String[] args) {
		
		String str="I am the boss of my world";
		
		int val = Arrays.stream(str.split(" ")).map(x->x.length())
		.sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		
		System.out.println(val);
	}

}
