import java.util.*;
/**
 * Reem Yousef ALmuatiri
 * 2231122265
 */

public class Validator
{ public static boolean checkParentheses(List<String> tokens) {
        Stack<String> stack = new Stack<>();
        for (String t : tokens) {
            if (t.equals("(")) {
                stack.push(t);
            } else if (t.equals(")")) {
                if (stack.isEmpty()) {
                    System.out.println("Error: stack is empty");
                    return false;
                }
                stack.pop();
            }
        }
        if (!stack.isEmpty()) {
            System.out.println("Error: stack is not empty");
            return false;
        }
        return true;
    }

    public static boolean isNumber(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return !s.isEmpty();
    }

    public static boolean isValid(List<String> tokens) {

        if (tokens.isEmpty()) {
            System.out.println("Error: empty expression");
            return false;
        }

        for (String t : tokens) {
            if (t.equals("INVALID")) {
                System.out.println("Error: invalid character found");
                return false;
            }
        }

        if (!checkParentheses(tokens)) return false;

        String ops = "+-*/^";

        if (ops.contains(tokens.get(0)) || ops.contains(tokens.get(tokens.size() - 1))) {
            System.out.println("Error: starts or ends with operator");
            return false;
        }

        for (int i = 0; i < tokens.size() - 1; i++) {

            String current = tokens.get(i);
            String next = tokens.get(i + 1);

            if (ops.contains(current) && ops.contains(next)) {
                System.out.println("Error: two operators in a row");
                return false;
            }

            if (current.equals("(") && (ops.contains(next) || next.equals(")"))) {
                System.out.println("Error: invalid expression inside parentheses");
                return false;
            }

            if (current.equals(")") && next.equals("(")) {
                System.out.println("Error: missing operator between parentheses");
                return false;
            }

            if (isNumber(current) && next.equals("(")) {
                System.out.println("Error: missing operator before '('");
                return false;
            }

            if (current.equals(")") && isNumber(next)) {
                System.out.println("Error: missing operator after ')'");
                return false;
            }
        }

        return true;
    }
}