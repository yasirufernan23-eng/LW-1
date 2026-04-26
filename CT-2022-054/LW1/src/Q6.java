import javax.swing.*;
import java.util.Scanner;

public class Q6 {
    public static void main() {
        JFrame frame=new JFrame();
        Scanner scanner=new Scanner(System.in);

        System.out.println("Input the Width:");
        int w=scanner.nextInt();

        System.out.println("Height:");
        int h=scanner.nextInt();

        System.out.println("Input Title:");
        String title=scanner.next();

        frame.setSize(w,h);
        frame.setTitle(title);
        frame.setVisible(true);
    }
}
