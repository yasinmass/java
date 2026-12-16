package digit_extraction;

public class print_odd_and_even_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12345;
		while(n>0) {
			int digit=n%10;
			if(digit%2==0) {
				System.out.println("it is even number : "+digit);
			}
			else {
				System.out.println("it is odd number : "+digit);
				
			}
			n=n/10;
		}
		

	}

}
