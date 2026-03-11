public class PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "A man a plan a canal Panama";
        String processed = input.replaceAll("\\s+", "").toLowerCase();

        if (isPalindrome(processed)) {
            System.out.println(input + " is a palindrome (case/space ignored).");
        } else {
            System.out.println(input + " is NOT a palindrome (case/space ignored).");
        }
    }

    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}