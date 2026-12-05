package gutPractice;

public class Sreeam26 {

	public static void main(String[] args) {
		
		String str = "education";
		             
		          Character result=str.chars()
		             .mapToObj(c->(char) c)
		             .filter(c->"aeiouAEIOU"  .indexOf(c)!=-1)
		             .skip(1)
		             .findFirst()
		             .orElse(null);
		          
		          System.out.println(result);
		             
		          

	}

}
