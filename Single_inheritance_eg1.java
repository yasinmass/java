package oops;


class father{
	
	int money =5000;
	void amount() {
		System.out.println("money : "+money);
	}
}

class son extends father{
	void son_money(){
		System.out.println("son using father money "+money);
	}
}



public class Single_inheritance_eg1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son s1=new son();
		s1.amount();
		s1.son_money();
		

	}

}
