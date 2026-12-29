package oops;

public class Palidrome {
	
	
	public static void palindrome(int a) {
		int b=a;
		int res=0;
		while(b>0) {
			int digit=0;
			digit = b%10;
			res=res*10+digit;
			b=b/10;
		}
		if(a==res) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}

	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		palindrome(232);
	}

}
