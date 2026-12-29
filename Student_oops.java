package oops;


class student{
	int id ;
	String name;
	
	void display() {
		System.out.println(id+" "+name);
	}
}

public class Student_oops {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s1 = new student();
		student s2 = new student();
		s1.id = 101;
		s1.name = "yasin";
		s2.id=102;
		s2.name="midhun";
		s1.display();
		s2.display();
		System.out.println(s1.id == s2.id);
		
		
	}

}
