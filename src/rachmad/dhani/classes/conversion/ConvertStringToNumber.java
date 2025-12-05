package conversion;
public class ConvertStringToNumber {
  public static void main(String[] args) {
    String number = "200";
    Integer parsToPrimitifValue = Integer.parseInt(number);
    Integer parsToWrapperClass = Integer.valueOf(number);

    System.out.println(parsToPrimitifValue);
    System.out.println(parsToWrapperClass);
  }
}
