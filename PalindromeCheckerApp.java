public class PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "madam";
        PalindromeStrategy strategy = new ReverseStrategy();  // swap in another impl
        boolean result = strategy.isPalindrome(input);
        System.out.println("Using " + strategy.getClass().getSimpleName() + ": "
            + input + (result ? " is" : " is NOT") + " a palindrome");
    }
}