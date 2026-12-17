package array;

public class Third_max_element_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,50,30,99,40};
		int max=0;
		int second=0;
		int third=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				third = second;
				second = max;
				max=arr[i];
			}
			else if(arr[i]>second) {
				third=second;
				second = arr[i];
			}
			else if(arr[i]>third) {
				third = arr[i];
			}

		}
		System.out.println("max : "+max+" second max : "+second+" third max : "+third);

	}

}
