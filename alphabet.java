package placement;
import java.util.*;
public class alphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		System.out.println(ch);
		if((ch>='A' && ch<='Z')|(ch>='a' && ch<='z')) {
			System.out.println("this is a alphabet letter");
		}
		else {
			System.out.println("this is not a alphabetic letter");
		}
		sc.close();

	}

}
