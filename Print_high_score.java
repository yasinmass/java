package array;

public class Print_high_score {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,30,50,70,100};
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>50) {
				count++;
			}
		}

		System.out.println("50+ score count : "+count);
	}

}
