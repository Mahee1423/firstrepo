package gutPractice;

public class SecLargest02 {

	public static void main(String[] args) {
		
		int [] arr= {12,45,67,23,89,54};
		
		int largest=Integer.MIN_VALUE;
		int secondlargest=Integer.MIN_VALUE;
		
		for(int num:arr) {
			
			if(num>largest) {
				
				secondlargest=largest;
				largest=num;
			}
			if(num>secondlargest && num!=largest) {
				num=secondlargest;
			}
		}
		
		System.out.println("sec largest:" + secondlargest);
		

	}

}
