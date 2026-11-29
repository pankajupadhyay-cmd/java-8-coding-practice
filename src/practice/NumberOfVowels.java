package practice;

import java.util.Arrays;

public class NumberOfVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="I am the learner of stream api";

		
		Arrays.stream(str.split(" ")).map(String::toUpperCase)
		.filter(x->x.replaceAll("[^AEIOU]", "")
				.length()==2).forEach(System.out::println);
		
	}

}
