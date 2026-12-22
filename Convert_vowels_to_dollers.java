package string;

public class Convert_vowels_to_dollers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin";
		String v="aeiou";
		s.replaceAll(v, "$");
		System.out.println(s);
		
		String result = "";
		for(int i=0 ;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'  || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'  ) {
				result+='$';
			}
			else {
				result+=ch;
			}
		}
		System.out.println(result);
		
		System.out.println("using inbuild");
		String s2="yasin mass";
		String res =  s2.replaceAll("[aeiouAEIOU]","#");
		System.out.println(res);

	}

}
