import javax.swing.*;
import java.util.Scanner;

public class Q2 {
    public static void main() {
        Scanner scanner=new Scanner(System.in);
        JFrame frame=new JFrame();

        System.out.println("Input the firstname:");
        String fs= scanner.next();
        System.out.println("Input the Lastname:");
        String ls= scanner.next();
        frame.setTitle(fs + " "+ ls);
        frame.setSize(800,600);
        frame.setVisible(true);
    }
}
