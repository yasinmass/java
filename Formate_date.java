package date;
import java.time.*;
import java.time.format.*;
public class Formate_date {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate date = LocalDate.now();
		DateTimeFormatter df=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		System.out.println(date.format(df));

	}

}
