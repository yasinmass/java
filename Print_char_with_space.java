package string;
import java.util.*;
public class Print_char_with_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(s);
		for(int i=0;i<s.length();i++) {
			System.out.print(s.charAt(i)+" ");
		}

	}

}
