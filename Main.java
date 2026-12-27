import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String value;

        if (args.length > 0) {
            value = String.join(" ", args);
        } else {
            System.out.print("Enter a word or phrase: ");
            Scanner scanner = new Scanner(System.in);
            value = scanner.nextLine();
        }

        if (isPalindrome(value)) {
            System.out.println("\"" + value + "\" is a palindrome.");
        } else {
            System.out.println("\"" + value + "\" is not a palindrome.");
        }
    }

    public static boolean isPalindrome(String value) {
        if (value == null) {
            return false;
        }

        String normalized = value.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
