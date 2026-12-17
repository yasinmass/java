package array;

public class Remove_duplicate_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,20,10,20,50};
		for(int i=0;i<arr.length;i++) {
			
			boolean alreadyprinted =false;
			for(int k=0;k<i;k++) {
				if(arr[k]==arr[i]) {
					alreadyprinted =true;
					break;
				}
			}
			if(alreadyprinted) {
				break;
			}
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println("repeated : " + arr[i]);
					break;
				}
			}
		}

	}

}
