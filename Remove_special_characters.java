package string;

public class Remove_special_characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello@!#$%";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);

	}

}
