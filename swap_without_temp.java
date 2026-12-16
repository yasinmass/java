package placement;
import java.util.*;

public class swap_without_temp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b = sc.nextInt();
		System.out.println("before swap");
		System.out.println("a ="+a);
		System.out.println("b ="+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("before swap");
		System.out.println("a ="+a);
		System.out.println("b ="+b);
		

	}

}
