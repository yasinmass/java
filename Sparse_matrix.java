package array;

public class Sparse_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{0,0,2},{0,0,2},{0,0,2}};
		int zero =0;
		int nonzero=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(arr[i][j]==0) {
					zero+=1;
				}
				else {
					nonzero+=1;
				}
			}
		}
		
		if(nonzero<zero) {
			System.out.println("sparse");
		}
		else {
			System.out.println("not a sparse");
		}

	}

}
