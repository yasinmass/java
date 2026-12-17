package digit_extraction;
import java.math.*;
import java.math.RoundingMode;

public class Big_decimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigDecimal num =new BigDecimal("12.34567");
		BigDecimal result = num.setScale(2,RoundingMode.HALF_UP);
		System.out.println(result);

	}

}
