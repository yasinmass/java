package digit_extraction;

public class sum_of_digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12345;
		int sum=0;
		while(n>0) {
			int digit = n%10;
			sum = sum + digit;
			n=n/10;
		}
		System.out.println(sum);

	}

}
