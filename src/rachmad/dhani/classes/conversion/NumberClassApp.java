package conversion;
public class NumberClassApp {
  public static void main(String[] args) {
    Byte thisByte = 10;
    Double thisDouble = 20.0;
    Float thisFloat = 3.14f;
    Long thisLong = 2L;
    Integer thisInteger = 6000;

    byte castByte = thisByte.byteValue();
    double castDouble = thisDouble.doubleValue();
    float castFloat = thisFloat.floatValue();
    long castLong = thisLong.longValue();
    int castInt = thisInteger.intValue();

    System.out.println(castByte);
    System.out.println(castDouble);
    System.out.println(castFloat);
    System.out.println(castLong);
    System.out.println(castInt);
  }
}
