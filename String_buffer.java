package string;

public class String_buffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// to modify string class 
		StringBuffer sb = new StringBuffer("java ");
		sb.append(" program");
		sb.insert(5, "language");
		System.out.println(sb);
	}

}
