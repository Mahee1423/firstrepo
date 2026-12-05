package gutPractice;

import java.util.Arrays;
import java.util.Comparator;

public class Stream21 {

	public static void main(String[] args) {
		
		String str="java stream api coding practice";
		
		String longg=Arrays.stream(str.split("\\s+"))
				           .max(Comparator.comparingInt(word->word.length()))
				           .orElse("not found");
		
		System.out.println(longg);
	}

}
