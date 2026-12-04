import java.util.*;
import java.io.*;
class Solution {

  static String options = "roygbv";
  static Integer best;

  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("input.txt"));
    int ret = 0;
    while (sc.hasNext()) {
      String line = sc.nextLine();
      best = null;
      rec("", line);
      System.out.println(best);
      ret += best;
    }
    System.out.println("Total="+ret);
    sc.close();
  }

  static void rec(String instruction, String line) {
    if (instruction.length() > 7
    || (best != null && instruction.length() > best)) {
      return;
    }
    for (char c : options.toCharArray()) {
      String ni = instruction + c;
      if (match(ni, line)) {
        best = best == null ? ni.length() : Math.min(best, ni.length());
      }
      rec(ni, line);
    }
  }

  static boolean match(String instr, String line) {
    String xx = instr;
    while (xx.length() < line.length()) {
      xx = xx + instr;
    }
    for (int i = 0; i < line.length(); i++) {
      if (line.charAt(i) != '?' && line.charAt(i) != xx.charAt(i)) {
        return false;
      }
    }
    return true;
  }

}
