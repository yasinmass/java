package oops;

class mobile{
	private String brand;
	private String model;
	private int price;
	
	public void setdata(String brand,String model,int price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	public void getdate() {
		System.out.println("brand name : "+this.brand);
		System.out.println("model  : "+this.model);
		System.out.println("price : "+this.price);
	}	
}

public class Encapsulation_mobile {
	public static void main(String[] args) {
		
		mobile m1=new mobile();
		m1.setdata("poco","m6",12000);
		m1.getdate();
	}
}
