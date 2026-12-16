package placement;
import java.util.*;
public class positive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		if(number>0) {
			System.out.println("this is a positive number");
		}
		else if(number<0) {
			System.out.println("this is a negative number");
		}
		else if(number==0) {
			System.out.println("this is zero number");
		}
		else {
			System.out.println("Invalid input");
		}
			
	}

}
