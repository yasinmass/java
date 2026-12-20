package Number;

public class Harshad_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=18;
		int sum =0;
		for(int i=1;n>0;i++) {
			int digit = n%10;
			sum +=digit;
			n=n/10;
		}
		if(n%sum==0) {
			System.out.println("Harchad number");
		}
		else {
			System.out.println("it is not a Harshad number");
		}

	}

}
