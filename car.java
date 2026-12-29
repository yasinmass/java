package oops;

class cars{
	String colour="white";
	int speed =0;
	void accelerate() {
		speed+=20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("colour: "+colour);
		System.out.println("Speed: "+speed);
	}
}

public class car {	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cars c1 = new cars();
		c1.accelerate();
		c1.display();
	}

}
