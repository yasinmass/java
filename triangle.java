package placement;
import java.util.*;
public class triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		if((a+b)>c) {
			System.out.println("possible to form a triangle");
		}
		else {
			System.out.println("not possible to form a triangle");
		}
		

	}

}
