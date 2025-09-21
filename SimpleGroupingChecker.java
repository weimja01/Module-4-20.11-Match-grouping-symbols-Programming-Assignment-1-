/*Jeff Weimer
 * Module 4 Assingment (1)
 * 9/21/2025
 */
import java.io.*;
import java.util.*;

public class SimpleGroupingChecker {
    
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java SimpleGroupingChecker <filename>");
            System.exit(1);
        }
        
        String filename = args[0];
        
        try {
            boolean isValid = checkGroupingSymbols(filename);
            
            if (isValid) {
                System.out.println("Grouping symbols are correctly paired!");
            } else {
                System.out.println("Grouping symbols are NOT correctly paired!");
            }
            
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    
    public static boolean checkGroupingSymbols(String filename) throws IOException {
        Stack<Character> stack = new Stack<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                // go through each character in the file.
                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);
                    
                    // if opening symbol, push on to the stack
                    if (isOpeningSymbol(ch)) {
                        stack.push(ch);
                        System.out.println("Found opening '" + ch + "' - pushed to stack. Stack size: " + stack.size());
                    } 
                    // check for a closing symbol, if its a closing symbol then compare it to the top of the stack. 
                    else if (isClosingSymbol(ch)) {
                        if (stack.isEmpty()) {
                            System.out.println("ERROR: Found closing '" + ch + "' but stack is empty!");
                            return false;
                        }
                        
                        char opening = stack.pop();
                        System.out.println("Found closing '" + ch + "' - popped '" + opening + "' from stack. Stack size: " + stack.size());
                        
                        if (!isMatchingPair(opening, ch)) {
                            System.out.println("ERROR: '" + opening + "' does not match '" + ch + "'");
                            return false;
                        }
                    }
                }
            }
        }
        
        // check for an empty stack at the end.
        if (!stack.isEmpty()) {
            System.out.println("ERROR: Stack not empty at end. Unmatched opening symbols: " + stack);
            return false;
        }
        
        System.out.println("SUCCESS: All symbols matched correctly!");
        return true;
    }
    
    private static boolean isOpeningSymbol(char ch) {
        return ch == '(' || ch == '{' || ch == '[';
    }
    
    private static boolean isClosingSymbol(char ch) {
        return ch == ')' || ch == '}' || ch == ']';
    }
    
    private static boolean isMatchingPair(char opening, char closing) {
        return (opening == '(' && closing == ')') ||
               (opening == '{' && closing == '}') ||
               (opening == '[' && closing == ']');
    }
}