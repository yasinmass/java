package array;

public class multiplication_2darray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[][]= {{1,2},{3,4}};
		int arr2[][]= {{5,6},{7,8}};
		int arr3[][]= new int [2][2];
		int sum=0;
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				for(int k=0;k<2;k++) {
					arr3[i][j]+=arr1[i][k]*arr2[k][j];
				}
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
