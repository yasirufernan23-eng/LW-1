import java.util.Scanner;

public class Q9 {
    public static void main() {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Input the sentence:");
        String sentence=scanner.nextLine();
        int last=sentence.length();


        System.out.println(sentence.length());
        System.out.println(sentence.substring(0,1));
        System.out.println(sentence.substring(last - 1));
    }
}
