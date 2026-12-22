package string;
import java.util.*;
public class Validate_10_digit_mobile_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String n="1234567899";
		if(n.matches("[0-9]{10}")) {
			System.out.println("vaild");
		}
		else {
			System.out.println("not valid");
		}
		
		
		

	}

}
