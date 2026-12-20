package array;

public class Left_rotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int rotate=2;
		for(int i=1;i<=rotate;i++) {
			int  first=arr[0];
			for(int j=0;j<n-1;j++) {
				arr[j]=arr[j+1];
			}
			arr[n-1]=first;
		}
		for(int k=0;k<n;k++) {
			System.out.print(arr[k]+" ");
		}

	}

}
