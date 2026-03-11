public class PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "madam";

        if (isPalindromeRecursive(word, 0, word.length() - 1)) {
            System.out.println(word + " is a palindrome (recursive check).");
        } else {
            System.out.println(word + " is NOT a palindrome (recursive check).");
        }
    }

    private static boolean isPalindromeRecursive(String s, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return isPalindromeRecursive(s, left + 1, right - 1);
    }
}