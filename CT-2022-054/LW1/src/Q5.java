import java.text.SimpleDateFormat;
import java.util.Date;

public class Q5 {
    public static void main(String[] args   ) {
        Date date=new Date();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("EEEE, MMMM dd, YYYY");
        System.out.println(simpleDateFormat.format(date));


    }
}
