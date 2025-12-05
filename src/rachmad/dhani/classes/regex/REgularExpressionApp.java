package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class REgularExpressionApp {
  public static void main(String[] args) {
    String data = "Hello iam jhon doe, i work for abc as engineer";
    Pattern pattern = Pattern.compile("[a-zA-Z]*[a]*[a-zA-Z]*");
    Matcher matcher = pattern.matcher(data);

    while (matcher.find()) {
      System.out.println(matcher.group());
    }
  }
}
