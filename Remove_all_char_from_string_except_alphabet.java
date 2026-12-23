package string;

public class Remove_all_char_from_string_except_alphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="yasinmass1345";
		String re= s.replaceAll("[^a-zA-Z]", "");
		System.out.println(re);

	}

}
