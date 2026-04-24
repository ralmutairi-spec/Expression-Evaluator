import java.util.*;
/**
 * Alaa Mohammed Awadh 
 * 2231164766 
 */
public class PostfixEvaluator
{
    public static int evaluate(List<String> postfix) {

        Stack<Integer> stack = new Stack<>();

        for (String token : postfix) {

            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {

                int b = stack.pop();
                int a = stack.pop();

                int result = 0;

                switch (token) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/": result = a / b; break;
                    case "^": result = (int)Math.pow(a, b); break;
                }

                stack.push(result);
            }
        }

        return stack.pop();
    }
}
