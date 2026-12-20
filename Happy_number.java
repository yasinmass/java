package Number;

public class Happy_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * happy number becomes 1 when adding continuosly the individual number of itself,
		*/
		int n=19;
		int number=0;
		
		while(true) {
			for(int i=1;n>0;i++) {
				int digit = n%10;
				number = number + digit*digit;
				n=n/10;
			}

			System.out.println(number);
			if(number==1) {
				System.out.println("happy number");
				break;
				
			}
			n=number;
			number=0;
		}

	}

}
