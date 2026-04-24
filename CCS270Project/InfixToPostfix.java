import java.util.*;
/**
 * Write a description of class InfixToPostfix here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InfixToPostfix{
    public static List<String> convert(List<String> tokens)
    {
        List<String> output = new ArrayList<>();
        Stack<String> stack = new Stack<>();

        for (String token : tokens)
        {
            if (token.matches("\\d+"))
            {
                output.add(token);
            }
            else if (token.equals("("))
            {
                stack.push(token);
            }
            else if (token.equals(")"))
            {
                while (!stack.isEmpty() && !stack.peek().equals("("))
                {
                    output.add(stack.pop());
                }
                stack.pop();
            }
            else
            {
                while (!stack.isEmpty() &&
                       precedence(stack.peek()) >= precedence(token))
                {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }

        while (!stack.isEmpty())
        {
            output.add(stack.pop());
        }

        return output;
    }

    public static int precedence(String op)
    {
        if (op.equals("+") || op.equals("-")) return 1;
        if (op.equals("*") || op.equals("/")) return 2;
        if (op.equals("^")) return 3;
        return 0;
    }
}