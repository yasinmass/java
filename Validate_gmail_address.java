package string;

public class Validate_gmail_address {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasinmass3069@gmail.com";
		if(s.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
			System.out.println("true ");
		}
		else {
			System.out.println("false");
		}

	}

}
