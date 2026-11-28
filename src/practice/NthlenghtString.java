package practice;

import java.util.Arrays;
import java.util.Comparator;

public class NthlenghtString {

	public static void main(String[] args) {
	
		
		String str="I am the boss of my world";
		
		Arrays.stream(str.split(" ")).sorted(Comparator.comparing
				(String :: length).reversed())
		.skip(1).findFirst().ifPresent(System.out::println);

	}

}
