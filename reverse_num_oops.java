package oops;
import java.util.*;
public class reverse_num_oops {

	public static int reverse(int a) {
		int re=0;
		for(int i=0;a>0;i++) {
			int digit = a%10;
			re = re*10+digit;
			a=a/10;
		}
		return re;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int result = reverse(a);
		System.out.println(result);
		
		

	}

}
