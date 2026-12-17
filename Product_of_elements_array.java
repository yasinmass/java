package array;

public class Product_of_elements_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20};
		int product =1;
		for(int i=0;i<arr.length;i++) {
			product *=arr[i];
		}
		System.out.println("product "+product);

	}

}
