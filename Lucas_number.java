package Number;

public class Lucas_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=6;
		int f1=2;
		int f2=1;
		int c;
		System.out.println(f1);
		System.out.println(f2);
		for(int i=3;i<=n;i++) {
			c=f1+f2;
			System.out.println(c);
			f1=f2;
			f2=c;
		}

	}

}
