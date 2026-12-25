package array;

public class Calculate_average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,30,50,70,50};
		int average=0;
		for(int i=0;i<a.length;i++) {
			average+=a[i];
		}
		System.out.println("average "+average/a.length);

	}

}
