package stringtut;

import java.util.SortedMap;

public class Stringex {
  /*  public static void main(String[] args) {
        String s = "sai";

        s.concat("mahesh");
        System.out.println(s);
    }
}
 string is immutable,it creates new object
2 ways to create
1.STring Literal
2.new keyword

== checks address reference
.=content value
 */
  public static void main(String[] args) {
      String s = "sai";
      String b= "sai";
      String a = new String("sai");
      System.out.print(s == a);
      System.out.print(s==b);
      System.out.print(s.equals("sai"));
  }
  }