package array;

public class move_zero_to_end_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,30,0,50,0};
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
