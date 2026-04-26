import java.util.Scanner;

public class Q11 {
    static void main() {
        Scanner scanner=new Scanner(System.in);

        System.out.println("First name:");
        String fs=scanner.next();

        System.out.println("Middle name:");
        String ms=scanner.next();

        System.out.println("Last name:");
        String ls=scanner.next();

        System.out.println(ls+"," +fs+ " " +ms.substring(0,1));
    }
}
