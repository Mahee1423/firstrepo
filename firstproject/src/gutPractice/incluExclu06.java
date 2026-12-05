package gutPractice;

public class incluExclu06 {

	public static void main(String[] args) {
		
		int [][] arr= {{1,2},{2,10},{3,9},{5,8}};
		
		int n=arr.length;
		
		int inclusion[]=new int[n];
		int exclusion []=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr.length;j++) {
				
				if(i!=j) {
					
					if(arr[j][0]<=arr[i][0]&& arr[i][1]<=arr[j][1]) {
						inclusion[i]=1;
						
					}
					if(arr[i][0]<=arr[j][0] && arr[j][1]<=arr[i][1]) {
						exclusion[i]=1;
					}
				}
			}
		}
		
		System.out.println("inclusion:");
		for(int x:inclusion) {
			System.out.print(x +" ");
		}
		System.out.println();
		
		System.out.println("exclusion:"  );
		for(int x:exclusion) {
			System.out.print(x +" ");
		}
	}

}
