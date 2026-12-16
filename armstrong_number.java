package digit_extraction;
import java.util.*;

public class armstrong_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			int p= (int)Math.pow(digit,3);
			sum=sum+p;
			n=n/10;
		}
		if(sum==temp) {
			System.out.println("it is armstrong number");
		}
		else {
			System.out.println("it is not a armstrong number");
		}

	}

}
