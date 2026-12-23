package Number;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="midhun";
		String s2="nudhim";
		boolean found = false;
		for(int i=0;i<s.length();i++) {
			if(s.length()!=s2.length()) {
				found = false;
				break;
			}
			else {
				char ch1 = s2.charAt(i);
				if(s.indexOf(ch1)==-1) {
					found=false;
					break;
				}
				else {
					found=true;
				}
			}
		}
		if(found==true) {
			System.out.println("it is anagram");
		}
		else {
			System.out.println("it is not a anagram");
		}

	}

}
