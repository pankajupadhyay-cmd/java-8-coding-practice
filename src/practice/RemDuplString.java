package practice;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RemDuplString {

	public static void main(String[] args) {
		
		String str="abbsddesaa";
		  String res = Arrays.stream(str.split("")).distinct()
				  .collect(Collectors.joining());
	System.out.print(res);
	}

}
