import java.util.Scanner;

public class pg10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String B = sc.next();

        int total = A.length() + B.length();

        System.out.println(total);

        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        char ch = Character.toUpperCase(A.charAt(0));
        System.out.print(ch + A.substring(1) + " ");

        char cd = Character.toUpperCase(B.charAt(0));
        System.out.print(cd + B.substring(1));

        sc.close();
    }
}