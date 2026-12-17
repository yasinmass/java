package array;
import java.util.*;
public class average_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the space for arr : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("enter five numbers : ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int average=0;
		
		for(int i=0;i<arr.length;i++) {
			average +=arr[i];
		}
		
		average = average/n;
		System.out.println("average : "+average);
		
		

	}

}
