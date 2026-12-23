package Number;

public class Pangram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasinmass";
		s=s.toLowerCase();
		boolean pangram = true;
		for(char ch='a';ch<='z';ch++){
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		System.out.println(pangram);
			

	}

}
