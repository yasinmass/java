package digit_extraction;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int f1=0;
		int f2=1;
		int c;
		for(int i=1;i<=n;i++) {
			System.out.print(f1+" ");
			c=f1+f2;
			f1=f2;
			f2=c;
		}
	}
}
