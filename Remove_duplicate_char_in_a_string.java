package string;

public class Remove_duplicate_char_in_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="java programming";
		String result = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(result.indexOf(ch)==-1) {
				result+=ch;
			}
		}
		System.out.println(result);

	}

}
