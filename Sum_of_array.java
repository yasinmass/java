package array;

public class Sum_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2},{3,4}};
		int sum=0;
		for(int i=0;i<2;i++) {
			sum+=arr[i][i];
		}
		System.out.println(sum);

	}

}
