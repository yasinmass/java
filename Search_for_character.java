package string;

public class Search_for_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "yasin";
		char target='a';
		boolean found = false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==target) {
				found = true;
				break;
			}
			
			
		}
		if(found==true) {
			System.out.println("found");
		}
		else {
			System.out.println("not found");
		}
		

	}

}
