import java.util.Scanner;

public class Palindrome {
    static boolean isPalindrome(String s) {
        String c = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return new StringBuilder(c).reverse().toString().equals(c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        System.out.println(isPalindrome(s) ? "Palindrome!" : "Not a palindrome.");
    }
}