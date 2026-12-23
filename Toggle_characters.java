package Number;

public class Toggle_characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello Manjith";
		String result ="";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch>='a' && ch<='z') {
				result=result + Character.toUpperCase(ch);
			}
			else if(ch >='A' && ch<='Z') {
				result = result + Character.toLowerCase(ch);
			}
			else {
				result+=ch;
			}
		}
		System.out.println(result);
		
		
		String s2="Hello midhun";
		StringBuilder result2 = new StringBuilder();
		for(int i=0;i<s2.length();i++) {
			char ch=s2.charAt(i);
			if(Character.isUpperCase(ch)) {
				result2.append(Character.toLowerCase(ch));
			}
			else if(Character.isLowerCase(ch)) {
				result2.append(Character.toUpperCase(ch));
			}
			else {
				result2.append(ch);
			}
		}
		
		System.out.println("using string build : "+ result2);
		
		
		

	}

}
