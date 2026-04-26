import java.util.Scanner;

public class Q8 {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the Sentence with an exlamation mark: ");
        String sentence=scanner.nextLine();

        int exl=sentence.indexOf('!');

        System.out.println(sentence.substring(0,exl));
        System.out.println(sentence.substring(exl+2));
    }
}
