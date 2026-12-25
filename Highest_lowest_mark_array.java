package array;

public class Highest_lowest_mark_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {80,50,70,30,100};
		int largest=arr[0];
		int small=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
			else {
				small = arr[i];
			}
		}
		System.out.println("largest mark : "+largest+" smallest : "+small);

	}

}
