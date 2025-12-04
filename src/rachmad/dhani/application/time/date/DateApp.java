package time.date;

import java.util.Date;

public class DateApp {
  public static void main(String[] args) {
    Date date = new Date();
    long milisecond = date.getTime();
    System.out.println(milisecond);
    System.out.println(date);
  }
}
