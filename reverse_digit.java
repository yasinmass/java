package digit_extraction;

public class reverse_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12345;
		int rev =0;
		while(n>0) {
			int digit =n%10;   // extract the last digit
			rev=rev*10+digit;  // adding digits into a rev variable
			n=n/10;				// remove the last digit
		}
		System.out.println(rev);
		
		

	}

}
