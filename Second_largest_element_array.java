package array;

public class Second_largest_element_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,344,40};
		int max=0;
		int second=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				second = max;
				max=arr[i];
			}
			else if(arr[i]>second) {
				second = arr[i];
			}
		}
		System.out.println("max : "+max+" second max : "+second);

	}

}
