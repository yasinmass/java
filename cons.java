package oops;

class students{
	int id;
	String name;
	
	students() {
		// TODO Auto-generated constructor stub
		id=34;
		name="yasin";
	}
	
	void display() {
		System.out.println(id+" "+name);
	}
	
}

public class cons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		students s1 = new students();
		s1.display();
		
	}

}
