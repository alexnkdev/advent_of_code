import java.util.*;
import java.io.*;
class Solution {

  static String options = "roygbv";
  static Integer best;

  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("input.txt"));
    int ret = 0;
    StringBuilder barcode = new StringBuilder();
    while (sc.hasNext()) {
      String line = sc.nextLine();
      barcode.append(line);
    }
    String a = barcode.toString();
    System.out.println(a.length());
    System.out.println(a);
    for (int len = 2; len <= a.length(); len++) {
        boolean good = true;
        for (int k = 0; k < a.length(); k++) {
            int pos = k % len;
            if (a.charAt(k) != '?' && a.charAt(pos) != '?' && a.charAt(pos) != a.charAt(k)) {
                good = false;
                break;
            }
        }
        if (good) {
            System.out.println(len);
            return;
        }
    }
    sc.close();
  }

}
