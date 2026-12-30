package oops;

class grand_father{
	int gf_money=5000;
}

class Father extends grand_father{
	int f_money = 5000000;
}

class Son extends Father{
	int s_money=50000000;
	int total_money = gf_money+f_money+s_money;
}



public class Multi_level_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s1=new Son();
		System.out.println(s1.total_money);

	}

}
