package string;
import java.util.*;
public class String_palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="madam";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
		}
		if(rev.equals(s)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
		

	}

}
