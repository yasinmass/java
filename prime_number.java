package digit_extraction;
import java.util.*;
public class prime_number {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count =0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count+=1;
			}
		}
		if(count<=2) {
			System.out.println("this is prime number");
		}
		else {
			System.out.println("this is not a prime number");
		}

	}

}
