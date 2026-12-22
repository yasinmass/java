package string;

public class Count_num_of_digits_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasin12345";
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isDigit(ch)) {
				count+=1;
			}
		}
		System.out.println(count);

	}

}
