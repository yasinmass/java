package array;

public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2},{4,5} };
		
		
		for(int j=0;j<2;j++) {
			for(int i=0;i<2;i++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
