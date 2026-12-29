package oops;

class st_detsils{
	private int age;
	public void setage(int age) {
		this.age=age;
	}
	
	public int getage() {
		return this.age;
	}
}
	


public class Get_and_set_data_oops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		st_detsils s1 = new st_detsils();
		s1.setage(19);
		int res = s1.getage();
		System.out.println(res);

	}

}
