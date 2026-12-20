package digit_extraction;

public class Print_digit_with_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =1234;
		int rev=0;
		for(int i=1;n>0;i++) {
			int digit=n%10;
			System.out.print(digit+" ");
			rev=rev*10+digit;
			n=n/10;
		}
		System.out.println();
		for(int j=1;rev>0;j++) {
			int digit=rev%10;
			System.out.print(digit+" ");
			rev=rev/10;
		}

	}

}
