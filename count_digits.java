package digit_extraction;

public class count_digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=12345;
		int count=0;
		while(a>0) {
			a=a/10;
			count++;
		}
		System.out.println(count);

	}

}
