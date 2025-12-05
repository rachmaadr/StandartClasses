package base64;

import java.util.Base64;

public class BaseApp {
  public static void main(String[] args) {
    String query = "jhon doe()      allice    robert";
    String encode = Base64.getEncoder().encodeToString(query.getBytes());
    System.out.println(encode);

    String decode = new String(Base64.getDecoder().decode(encode));
    System.out.println(decode);
  }
}
