package digit_extraction;

public class Split_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long n = 9876543210L;

		long first = n / 10000000;
		long second = (n / 10000) % 1000;
		long third = n % 10000;

		System.out.println(first + "-" + second + "-" + third);

	}

}
