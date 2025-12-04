public class StringApp {
  public static void main(String[] args) {
    String name = "Jhon Doe with allice";
    String nameToLowerCase = name.toLowerCase();
    String nameToUpperCase = name.toUpperCase();
    int nameLength = name.length();
    boolean isNameStartWithString = name.startsWith(name);
    boolean isNameEndWithString = name.endsWith(name);

    System.out.println(nameToUpperCase);
    System.out.println(nameToLowerCase);
    System.out.println(nameLength);
    System.out.println(isNameStartWithString);
    System.out.println(isNameEndWithString);
  }
}
