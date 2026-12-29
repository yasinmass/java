package oops;

class student_details{
	private int rollno;
	private String name;
	public void setdata(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("roll no: "+rollno);
		System.out.println("name: "+name);
	}
}


public class setdata_oop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student_details s1=new student_details();
		s1.setdata(10,"yasin");
		s1.display();
	}

}
