import java.util.*;
/**
 * Reem Yousef ALmutairi
 * 2231122265
 */


public class Tokenizer
{public static List<String> tokenize(String exp) {

        List<String> tokens = new ArrayList<>();
        exp = exp.replace(" ", "");
        int i = 0;

        while (i < exp.length()) {
            char c = exp.charAt(i);

            if (Character.isDigit(c)) {
                String num = "";
                while (i < exp.length() && Character.isDigit(exp.charAt(i))) {
                    num += exp.charAt(i);
                    i++;
                }
                tokens.add(num);

            } else if ("+-*/^()".indexOf(c) != -1) {
                tokens.add(String.valueOf(c));
                i++;

            } else {
                tokens.add("INVALID");
                i++;
            }
        }
        return tokens;
    }
}