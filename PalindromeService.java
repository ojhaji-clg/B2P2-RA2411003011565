public class PalindromeService {
    public boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("\\s+", "");
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equalsIgnoreCase(reversed);
    }
}
