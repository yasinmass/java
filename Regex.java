package string;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Regex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// regular expression 
		String s="Hello123";
		Pattern p=Pattern.compile("\\w+");  //for finding
		Matcher m=p.matcher(s);  // compare
		if(m.find()) {
			System.out.println("true "+m.group());
		}
		else {
			System.out.println("false");
		}
		
		

	}

}
