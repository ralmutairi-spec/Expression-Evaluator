import java.util.*;
/**
 * 
 */
public class Main
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter expression: ");
        String input = sc.nextLine();

        List<String> tokens = Tokenizer.tokenize(input);
        System.out.println("Tokens: " + tokens);

        if (Validator.isValid(tokens)) {
            System.out.println("Valid! Sending to conversion...");
            
            List<String> postfix = InfixToPostfix.convert(tokens);
            System.out.println("Postfix: " + postfix);
int result = PostfixEvaluator.evaluate(postfix);

    System.out.println("Result: " + result);
            
        } else {
            System.out.println("Fix the expression and try again.");
        }
    }
}
