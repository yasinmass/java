package string;

public class Remove_all_spaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin mass yasin";
		String result = s.replaceAll(" ", "");
		System.out.println(result);
		
		
		String s2="yasin mass yasin";
		String result2="";
		for(int i=0;i<s2.length();i++) {
			char ch = s2.charAt(i);
			if(ch==' ') {
				continue;
			}
			else {
				result2+=ch;
			}
		}
		System.out.println(result2);

	}

}
