public class ReverseStrategy implements PalindromeStrategy {
    public boolean isPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return s.equals(rev);
    }
}
