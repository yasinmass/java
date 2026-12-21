package string;

public class select_char_from_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="java programming";
		System.out.println(s.indexOf("m"));
		s=s.substring(0,3);
		System.out.println(s);
//		
		String pro="java,python,sql";
		String arr[]=pro.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
		
		String s1=new String("yasin");
		String s2=new String("yasin");
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));

	}

}
