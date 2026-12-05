import java.util.*;
import java.io.*;
class Solution {

    static Set<Integer> reached = new HashSet<>();

  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("input.txt"));
    String line = sc.nextLine();
    String[] buttons = line.split(" ");
    String current = "0";
    rec(current, buttons, 0);
    int ret = 0;
    for (int x : reached) {
        ret += x;
    }
    System.out.println(reached);
    System.out.println(ret);
    sc.close();
  }

  static void rec(String current, String[] buttons, int len) {
    if (reached.contains(Integer.parseInt(current))) {
        return;
    }
    System.out.println(current);
        reached.add(Integer.parseInt(current));
        for (int i = 0; i < buttons.length; i++) {
            String btn = buttons[i];
            if (btn.indexOf("->") >= 0) {
                char from = btn.charAt(1);
                char to = btn.charAt(4);
                String newVal = "";
                for (int k = 0; k < current.length(); k++) {
                    if (current.charAt(k) == from) {
                        newVal += to;
                    } else {
                        newVal += current.charAt(k);
                    }
                }

                rec(newVal.length() > 4 ? current : newVal, buttons, len + 1);
            } else if (btn.equals("[oct]")) {
                int currentVal = Integer.parseInt(current);
                String newVal = "" + Integer.toString(currentVal, 8);
                rec(newVal.length() > 4 ? current : newVal, buttons, len + 1);
            } else if (btn.indexOf("*") >= 0) {
                Integer val = Integer.parseInt(btn.substring(2, btn.length() - 1));
                Integer curVal = Integer.parseInt(current);
                String newVal = "" + (curVal * val);
                rec(newVal.length() > 4 ? current : newVal, buttons, len + 1);
            } else if (btn.equals("[bksp]")) {
                String sub = current.substring(0, current.length() - 1);
                if (sub.equals("")) {
                    sub = "0";
                }
                rec(sub.length() > 4 ? current : sub, buttons, len + 1);
            } else if (btn.indexOf("[/") >= 0) {
                Integer val = Integer.parseInt(btn.substring(2, btn.length() - 1));
                Integer curVal = Integer.parseInt(current);
                String newVal = "" + (curVal / val);
                rec(newVal.length() > 4 ? current : newVal, buttons, len + 1);
            } else {
                Integer val = Integer.parseInt(
                    btn.substring(1, btn.length() - 1));
                    String newVal = current + "" + val;
                rec(newVal.length() > 4 ? current : newVal, buttons, len + 1);
            }
        }
  }

}
