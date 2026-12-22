package string;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Cheack_wheater_string_contains_only_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasinmass";
		Pattern p=Pattern.compile("[a-zA-Z]+");
		Matcher m = p.matcher(s);
		if(m.find()) {
			System.out.println("true "+m.group());
			
		}
		else {
			System.out.println("false "+m.group());
		}
		

	}

}
