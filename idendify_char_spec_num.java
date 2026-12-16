package placement;
import java.util.*;
public class idendify_char_spec_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char a= sc.next().charAt(0);
		if((a>='A' && a<='Z')|(a>='a' && a<='z')) {
			System.out.println("this is character  "+a);
		}
		else if(a>='0' && a<='9') {
			System.out.println("this is number  "+a);
			
		}
		else {
			System.out.println("this is special character  "+a);
		}
		
	}

}
