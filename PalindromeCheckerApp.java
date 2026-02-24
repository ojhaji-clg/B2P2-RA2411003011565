
public class PalindromeCheckerApp {
    public static void main(String[] args) {

        String original = "level";
        char[] originalarray = original.toCharArray();
        
        int start = 0;
        int end = originalarray.length -1;

        boolean isPalindrome = true;

        while(start < end) {
            if(originalarray[start] == originalarray[end]){
                isPalindrome = true;
                start++;
                end--;
            }
            else {
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome){
            System.out.println("The input string is palindrome");

        }else {
            System.out.println("The input string is not palindrome");
        }

        
    }
}