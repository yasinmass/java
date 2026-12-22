package string;

public class Extract_all_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin1234";
		String result1 = s.replaceAll("[0-9]", "");
		System.out.println(result1);
		
		String s2="yasin1234";
		String result2="";
		for(int i=0;i<s2.length();i++) {
			char ch = s2.charAt(i);
			if(ch<='9' && ch>='0') {
				continue;
			}
			else {
				result2+=ch;
			}
		}
		System.out.println(result2);

	}

}
