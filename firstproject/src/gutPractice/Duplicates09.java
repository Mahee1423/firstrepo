package gutPractice;

public class Duplicates09 {

	public static void main(String[] args) {
		
		int [] arr= {2,2,2};
		
        int i=0;
        for(int j=1;j<arr.length;j++) {
        	if(arr[i]!=arr[j]) {
        		i++;
        		arr[i]=arr[j];
        	}
        
        }
        int length=i+1;
        System.out.println("length=" +length);
	}

}
