package string;

public class Count_speacial_char_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yAsin#%@%^";
		int count =0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch<='9' && ch>='0') {
				continue;
			}
			else if((ch>='A' && ch<='Z' ) || ( ch>='a' && ch<='z' )) {
				continue;
			}
			else {
				count++;
			}
		}
		System.out.println(count);

	}

}
