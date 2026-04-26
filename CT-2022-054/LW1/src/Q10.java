import java.util.Scanner;

public class Q10 {
    public static void main() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the sentence:");
        String sentence=scanner.nextLine();
        int length=sentence.length();
        int md=length/2;
        System.out.println(sentence.substring(md,md+1));


    }
}
