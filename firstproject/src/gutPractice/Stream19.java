package gutPractice;

public class Stream19 {

	
	//first non repeated char
	public static void main(String[] args) {
		
		String str="programming";
		
		String non=str.chars()
				    .mapToObj(c->String.valueOf((char)c))
				    .filter(c->str.indexOf(c)!=str.lastIndexOf(c))
				    .findFirst()
				    .orElse("not found");
				   
		
		System.out.println(non);
		
		

	}

}
