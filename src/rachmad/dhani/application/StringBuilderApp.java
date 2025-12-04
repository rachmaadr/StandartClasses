public class StringBuilderApp {
  public static void main(String[] args) {
    StringBuffer stringBuffer = new StringBuffer();
    stringBuffer.append("Jhon Doe");
    stringBuffer.append("with wifey");
    stringBuffer.append("her name is");
    stringBuffer.append("Allice");

    String fullStatement = stringBuffer.toString();
    System.out.println(fullStatement);

    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Udinnn ");
    stringBuilder.append("goes to ");
    stringBuilder.append("school ");
    stringBuilder.append("with his ");
    stringBuilder.append("friends.");

    String fullString = stringBuilder.toString();
    System.out.println(fullString);
  }
}
