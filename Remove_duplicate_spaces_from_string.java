package string;

public class Remove_duplicate_spaces_from_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin  mass      yasin    rffd";
		boolean space = true;
		String result = "";
		for(int i=0;i<s.length();i++) {
			
			char ch = s.charAt(i);
			if((ch>='a' && ch<='z') ||(ch>='A' && ch<='Z' ) || (ch==' ' && space==true)) {
				result+=ch;
				if(ch==' ') {
					space=false;
				}
				else {
					space=true;
				}
				
			}
			else if(space==false) {
				continue;
			}

		}
		System.out.println(result);

		
		

	}

}
