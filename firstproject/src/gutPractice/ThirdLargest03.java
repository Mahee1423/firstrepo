package gutPractice;

public class ThirdLargest03 {

	public static void main(String[] args) {
		
		int arr[]= {10,20,4,45,99};
		
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		int third=Integer.MIN_VALUE;
		
		for(int num:arr) {
			
		    if(num>first) {
		    	
		    	third=second;
		    	second=first;
		    	first=num;
		    }
		    else if(num>second && num!=first ) {
		    	third=second;
		    	second=num;
		    }
		    
		    else if(num>third && num!=second && num!=first) {
		    	third=num;
		    }
		}
		
		System.out.println("third largest:" +third);
		System.out.println("sec largest:" +second);

	}

}
