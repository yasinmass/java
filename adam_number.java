package Number;

public class adam_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1.revrese the number 2.square the input number
		//3.
		int n=12;
		int temp =12;
		int reverse=0;
		for(int i=1;n>0;i++) {
			int digit = n%10;
			reverse = reverse * 10 + digit;
			n=n/10;
		}
		
		int square =temp*temp;
		int sq_of_rev_input=reverse*reverse;
		
		
		int rev_square=0;
		while(square>0) {
			int digit = square%10;
			rev_square=rev_square*10+digit;
			square=square/10;
		}
		

		System.out.println("rev sq"+rev_square);
		
		
		if(rev_square==sq_of_rev_input) {
			System.out.println("it is adam number");
		}
		else{
			System.out.println("it is not a adam number");
		}


	}

}
