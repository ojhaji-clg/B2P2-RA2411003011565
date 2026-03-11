public class PalindromeCheckerApp {

    public static void main(String[] args) {
        PalindromeService service = new PalindromeService();
        String input = "Racecar";
        boolean result = service.isPalindrome(input);
        System.out.println(input + (result ? " is" : " is NOT")
            + " a palindrome (via service).");
    }
}