package atmMachine;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateAndTime {
   public static String sysDateTime() {
	   DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/mm/yyyy hh:mm:ss");
	   LocalDateTime ldt=LocalDateTime.now();
	   return ldt.format(dtf);   
   }
}
