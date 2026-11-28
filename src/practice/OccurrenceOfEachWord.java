package practice;
import java.util.*;
import java.util.stream.Collectors;

public class OccurrenceOfEachWord {

	public static void main(String[] args) {
		
		String str="I am the boss but boss Boss and i in the world";
		
	Map<String, Long> res = Arrays.stream(str.split(" ")).collect(Collectors
			.groupingBy(x->x,Collectors.counting()));
	
	System.out.println(res);

	}

}
