package array;

public class matrix_addition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3},{4,5,6}};
		int add=0;
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				add +=arr[i][j];
			}
		}
		System.out.println("add : "+add);
	}	

}
