package array;

public class Check_array_sorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,40};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					count+=1;
					System.out.println(arr[j]);
				}
			}
//			if(count!=0) {
//				System.out.println("array is not sorted ");
//				break;
//			}
		}
		if(count==0) {
			System.out.println("array is sorted ");
		}
		System.out.println(count);
		

	}

}
