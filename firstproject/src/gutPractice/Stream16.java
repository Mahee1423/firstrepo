package gutPractice;

public class Stream16 {

	public static void main(String[] args) {
		
		
		String str="education";
		
		long count=str.chars()
				    .filter(c->"aeiou".indexOf(c)!=-1)
				    .count();
		
		System.out.println(count);

	}

}
