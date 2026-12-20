package Number;

public class Strong_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=145;
		int temp=n;
		int sum=0;
		int result=0;
		for(int i=0;n>0;i++) {
			int digit = n%10;
			int fact=1;
			
			for(int j=1;j<=digit;j++) {
				fact=fact *j;
			}
			
			result=result+fact;
			n=n/10;
		}
		
		System.out.println("n : "+temp);
		System.out.println("result : "+result);
		if(result==temp) {
			System.out.println("strong number");
		}
		else {
			System.out.println("not a strong number");
		}

	}

}
