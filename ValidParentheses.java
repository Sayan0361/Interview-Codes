// | Input    | Output  | Explanation                                                       |
// | -------- | ------- | ----------------------------------------------------------------- |
// | `{}`     | `True`  | Properly balanced — every opening has a matching closing bracket. |
// | `[{()}]` | `True`  | Balanced nested brackets — order and pairing are correct.         |
// | `{[}]`   | `False` | Incorrect order — does not close properly.                        |
// | `(()`    | `False` | One opening bracket not closed.                                   |
// | `)`      | `False` | Closing bracket appears before any opening.                       |                      |

import java.util.Scanner;
import java.util.Stack;

public class ValidParentheses {

    public static boolean isOpen(char ch) {
        return ch == '{' || ch == '[' || ch == '(';
    }

    public static boolean isMatching(char open, char close) {
        return (open == '{' && close == '}')
            || (open == '[' && close == ']')
            || (open == '(' && close == ')');
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String st = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            boolean ans = true;

            for (int i = 0; i < st.length(); i++) {
                char ch = st.charAt(i);

                if (isOpen(ch)) {
                    stack.push(ch);
                } else {
                    if (stack.isEmpty() || !isMatching(stack.peek(), ch)) {
                        ans = false;
                        break;
                    }
                    stack.pop();
                }
            }

            // if stack not empty after traversal → some openings never closed
            if (!stack.isEmpty()) ans = false;

            System.out.println(ans ? "True" : "False");
        }
    }
}


