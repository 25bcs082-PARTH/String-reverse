import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the set of words you want to reverse:");
        String x = sc.nextLine();
        StringBuilder sb = new StringBuilder(x);
        for (int i = 0;i< sb.length()/2 ;i++){
            char c = sb.charAt(i);
            sb.setCharAt(i,sb.charAt(sb.length()-i-1));
            sb.setCharAt(sb.length()-i-1,c);
        }
        System.out.print("The reversed set of word is:");
        System.out.println(sb);

    }
}
