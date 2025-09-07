import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.SimpleFormatter;

public class DateDemo {
    public static void main(String[] args) throws Exception {
        Date d = new Date();
        //Convert to date to String
        System.out.println(d);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String format = sdf.format(d);
        System.out.println(format);


        SimpleDateFormat sdf1 = new SimpleDateFormat("MM/dd/yyyy");
        String format1 = sdf1.format(d);
        System.out.println(format1);


        //Convert to String to date
        SimpleDateFormat sdf3 = new SimpleDateFormat("MM/dd/yyyy");
        Date prase = sdf3.parse("09/07/202       5");
        System.out.println(prase);


        // Java 8 Changes in Date and Time
        LocalDate ld =  LocalDate.now();
        System.out.println(ld);

        LocalTime time =  LocalTime.now();
        System.out.println(time);

        ld = ld.plusDays(3);
        System.out.println(ld);

        ld = ld.plusMonths(3);
        System.out.println(ld);

        ld = ld.plusYears(  3);
        System.out.println(ld);


    }
}
