package practice;

import java.util.Arrays;
import java.util.Comparator;

public class HighestLengthString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="I am the boss of my world";
		
		String res = Arrays.stream(str.split(" ")).max(Comparator.comparingInt(String::length))
		.get();
		System.out.println(res);
	
		
		
	}

}
