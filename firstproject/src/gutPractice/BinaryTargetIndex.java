package gutPractice;

public class BinaryTargetIndex {

	public static void main(String[] args) {
		
		int [] arr= {10,20,30,40,50,60};
		
		int target=40;
		
		int left=0;
		
		int right=arr.length-1;
		
		int result=-1;
		
		while(left<=right) {
			int mid=(left+right)/2;
		
			if(arr[mid]==target) {
				result=mid;
				break;
			}
			else if(arr[mid]<target) {
				left=mid+1;
			}
			else if(arr[mid]>target) {
				right=mid-1;
			}
			
		}
		System.out.println("index:" +result);

	}

}
