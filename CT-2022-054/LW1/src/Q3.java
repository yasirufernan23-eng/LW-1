import java.util.Scanner;

public class Q3 {
    public static void main() {
        Scanner scanner=new Scanner(System.in);

        System.out.println("First Name:");
        String fs=scanner.next();

        System.out.println("Middle Name:");
        String ms=scanner.next();

        System.out.println("Last name:");
        String ls=scanner.next();

        System.out.println(fs+ " " +ms.substring(0,1)+ "." +" " +ls);
    }
}
