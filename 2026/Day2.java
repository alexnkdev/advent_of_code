import java.util.*;
import java.io.*;
class Solution {

  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("input.txt"));
    String line = sc.nextLine();
    String pattern = "roygbv";
    int current = 1;
    int travel = 0;
    int[] count = new int[26];
    for (int i = 0; i < line.length(); i++) {
      count[line.charAt(i) - 'a']++;
    }
    for (int i = 0; i < line.length(); i++) {
      char c = line.charAt(i);
      int maxTravel = 0;
      int maxCurrent = 0;
      char maxP = 'x';
      for (char p : pattern.toCharArray()) {
        if (count[p - 'a'] == 0) {
          continue;
        }
        int curTravel = 0;
        int curCurrent = current;
        while (pattern.charAt(curCurrent) != p) {
          curTravel++;
          curCurrent = (curCurrent + 1) % pattern.length();
          // current = (current + 1) % pattern.length();
        }
        if (curTravel > maxTravel) {
          maxTravel = curTravel;
          maxCurrent = curCurrent;
          maxP = p;
        }
      }
      current = (maxCurrent + 1) % pattern.length();
      count[maxP - 'a']--;
      travel += maxTravel;
      travel++;
      System.out.println(c + " " + maxTravel + " "+ maxP);
    }
    System.out.println(travel);
    sc.close();
  }

}
