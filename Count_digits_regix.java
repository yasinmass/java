package string;

public class Count_digits_regix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin1234$%^&";
		int count= s.replaceAll("[a-zA-Z0-9]","").length();
		System.out.println(count);
		
	}

}
