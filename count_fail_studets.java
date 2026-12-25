package array;

public class count_fail_studets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {20,50,70,30,50};
		int count =0;
		for(int i=0;i<a.length;i++) {
			if(a[i]<35) {
				count++;
			}
		}
		System.out.println("failed students "+ count);
	}

}
