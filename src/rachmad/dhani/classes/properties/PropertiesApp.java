package properties;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesApp {
  public static void main(String[] args) {
    try {
      Properties properties = new Properties();
      properties.load(new FileInputStream("application.properties"));
      String host = properties.getProperty("database.host");

      System.out.println(host);
      System.out.println(properties.getProperty("database.username"));
      System.out.println(properties.getProperty("database.password"));

      properties.put("hobby", "coding");
      properties.store(new FileOutputStream("application.properties"), "my comment");
    } catch (FileNotFoundException exception) {
      System.out.println("Error: " + exception.getMessage());
    } catch (IOException exception) {
      System.out.println("error:" + exception.getMessage());
    }
  }
}
