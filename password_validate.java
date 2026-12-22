package string;

public class password_validate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// more than 8 digit , loweraces , uppercase , special char
		String s="Yasin14@";
		if(s.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}$")) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		
		//incomplated
	}

}
