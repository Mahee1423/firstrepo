package gutPractice;

public class Stream18 {

	public static void main(String[] args) {
		
		String str="banana"	;
		
	    char ch='a';
	    
	    long count=str.chars()
                       .filter(c->c==ch)
                       .count();
	    
	    System.out.println(count);
				
	
	}

}
