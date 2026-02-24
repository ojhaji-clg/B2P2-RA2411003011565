import java.util.*;
public class PalindromeCheckerApp {
    public static void main(String[] args) {

        // Original String
        String original = "madam";

        // Create Stack
        Stack<Character> stack = new Stack<>();

        // Push all characters into stack
        for (int i = 0; i < original.length(); i++) {
            stack.push(original.charAt(i));
        }

        // Pop characters and build reversed string
        String reversed = "";

        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }

        // Compare original and reversed
        if (original.equals(reversed)) {
            System.out.println("The input string is palindrome");
        } else {
            System.out.println("The input string is not palindrome");
        }
    }
}