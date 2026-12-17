package patterns;

public class Intervel_varsity_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int row=4;
		int col=3;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=col;j++) {
				if(j==2 && i==2) {
					System.out.print(1);
				}
				else if(j==2 && i==3) {
					System.out.print(2);
				}
				else {
					System.out.print(3);
				}
			}
			System.out.println();
		}

	}

}
