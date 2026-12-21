package string;

public class string_substring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s="java programming";
		System.out.println(s.indexOf("m"));
		s=s.substring(0,3);
		System.out.println(s);
		
		
		
		String pro="java,python,sql";
		String arr[]=pro.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
