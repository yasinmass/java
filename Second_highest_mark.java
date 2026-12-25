package array;

public class Second_highest_mark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {30,40,50,60,10};
		int first=a[0];
		int second=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>first) {
				second=first;
				first=a[i];
			}
			else if(a[i]<second){
				second=a[i];
			}
		}
		System.out.println("second high mark : "+second);
		System.out.println("second high mark : "+first);
	}

}
