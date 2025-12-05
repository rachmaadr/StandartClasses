package join;
import java.util.StringJoiner;

public class StringJoinerApp {
  public static void main(String[] args) {
    String[] names = { "Jhon Doe", "Robert", "Hudson" };
    StringJoiner joiner = new StringJoiner("||", "[", "]");
    for (var name : names) {
      joiner.add(name);
    }
    System.out.println(joiner.toString());
  }

}
