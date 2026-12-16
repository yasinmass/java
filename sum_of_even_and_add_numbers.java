package digit_extraction;
import java.util.*;
public class sum_of_even_and_add_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int odd =0;
		int even =0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				even = even + i;
			}
			else {
				odd = odd +i;
			}
		}
		System.out.println("even numbers : "+even);
		System.out.println("odd numbers : "+odd);

	}

}
