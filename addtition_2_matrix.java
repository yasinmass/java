package array;

public class addtition_2_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[][]= {{1,2},{4,5}};
		int arr2[][]= {{1,2},{4,5}};
		int arr3[][]= new int [2][2];
		
		System.out.println("matrix 1");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr1[i][j]+ " ");
			}
			System.out.println();
		}
		System.out.println("matrix 2");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr2[i][j]+ " ");
			}
			System.out.println();
		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr3[i][j]=arr1[i][j] + arr2[i][j];
			}
		}
		System.out.println("matrix 1+2");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr3[i][j]+ " ");
			}
			System.out.println();
		}
		

	}

}
