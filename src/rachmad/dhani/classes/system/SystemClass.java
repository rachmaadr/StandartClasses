package system;

public class SystemClass {
  public static void main(String[] args) {
    System.out.println(System.currentTimeMillis());
    System.gc();
    System.exit(1);
  }
}
