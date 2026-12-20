package array;
import java.util.*;;
public class array_2d {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		
		int array2d[][] = {{1,2,3},{4,5,6},{8,9,10}}; 
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(array2d[i][j]+" ");
			}
			System.out.println();
			
		}
//		int arr[]= {1,2};
//		int arr2[]= new int [2];
		int array2duser[][]= new int[3][3];
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				array2duser[i][j]=sc.nextInt();
			}
		}
		
		

		
		

	}

}
