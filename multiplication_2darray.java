package array;

public class multiplication_2darray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[][]= {{1,2},{4,5}};
		int arr2[][]= {{1,2},{4,5}};
		int arr3[][]= new int [2][2];
		int sum=0;
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				for(int k=0;k<2;k++) {
					sum +=arr1[i][j]*arr2[j][k];
				}
//				arr3[i][j]=sum;
			}
		}
			
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr3[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
