package array;

public class max_n_min_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,-2,9,-10,4};
		int largest =arr[0];
		int smallest = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
			else if(arr[i]>largest){
				largest=arr[i];
			}
		}
		System.out.println(largest);
		System.out.println(smallest);
	}

}
