package placement;
import java.util.*;
public class max_num_by_ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b= sc.nextInt();
		int c = sc.nextInt();
		int largest =0;
		if((a>b) && (a>c)) {
			largest=a;
		}
		else if (b>c) {
			largest = b;
		}
		else {
			largest=c;
		}
		System.out.println(largest);

	}

}
