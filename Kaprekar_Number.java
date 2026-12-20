package Number;

public class Kaprekar_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int temp=n;
		int square=n*n;
		int count=0;
		for(int i=1;n>0;i++) {
			int digit =n%10;
			count++;
			n=n/10;
		}
		System.out.println("count "+count);
		System.out.println("count "+square);
		
		int div=1;
		for(int j=1;j<=count;j++) {
			div*=10;
		}
		
		int left=square/div;
		int right=square%div;
		System.out.println("left "+left);
		System.out.println("div "+div);
		System.out.println("right "+right);
		
		if(right+left==temp) {
			System.out.println("kaprekar number");
		}
		else {
			System.out.println("it is not a kaprekar number");
			
		}

	}

}
