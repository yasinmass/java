package platform;

class string_merge{
	String merge(String s1,String s2) {
		StringBuffer sb = new StringBuffer();
		int i=0;
		while(i<s1.length() || i<s2.length()) {
			if(i<s1.length()) {
				sb.append(s1.charAt(i));
			}
			if(i<s2.length()) {
				sb.append(s2.charAt(i));
			}
			i++;
		}
		return sb.toString();
	}
}


public class Merge_string_alternatively {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="captain";
		String s2 = "mass";
		string_merge sm=new string_merge();
		String r = sm.merge(s1, s2);
		System.out.println(r);
	}

}
