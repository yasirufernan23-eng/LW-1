import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

public class Q4 {
    public static void main() {
        Date date= new Date();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd MMMM yyyy");
        System.out.println(simpleDateFormat.format(date));
    }
}
