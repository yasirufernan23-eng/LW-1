import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Q7 {
    public static void main() {
        JFrame frame=new JFrame();
        Date date=new Date();
        SimpleDateFormat simpleDateFormat= new SimpleDateFormat("h:mm:ss a");
        String time=simpleDateFormat.format(date);

        frame.setSize(800,600);
        frame.setTitle(time);
        frame.setVisible(true);
    }
}
