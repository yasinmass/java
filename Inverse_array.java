package array;

public class Inverse_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double a=1,b=2;
		double c=3,d=4;
		double determinant = (a*d)-(b*c);
		if(determinant==0) {
			System.out.println("inverse doesnt exists");
		}
		else {
			System.out.println("inverse matrix exists");
			System.out.println(d/determinant+" "+(-b/determinant));
			System.out.println((-c/determinant)+" "+a/determinant);
		}

	}

}
