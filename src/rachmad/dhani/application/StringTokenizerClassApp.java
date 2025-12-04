import java.util.StringTokenizer;

public class StringTokenizerClassApp {
  public static void main(String[] args) {
    String name = "jhon doe, allice, pogoh";
    StringTokenizer tokenizer = new StringTokenizer(name, ",");
    while (tokenizer.hasMoreTokens()) {
      String token = tokenizer.nextToken();
      System.out.println(token);
    }
  }
}
