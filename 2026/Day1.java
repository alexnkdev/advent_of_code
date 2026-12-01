import java.util.*;
import java.io.*;
class Solution {

  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("input.txt"));
    List<Integer> llc = new ArrayList<>();
    Map<Integer, Integer> freq = new HashMap<>();
    while (sc.hasNext()) {
      int val = sc.nextInt();
      freq.put(val, freq.getOrDefault(val, 0) + 1);
    }
    Integer max1, max2, max3;
    max1 = null;
    max2 = null;
    max3 = null;
    for (Integer key : freq.keySet()) {
      int freqq = freq.get(key);
      if (max1 == null || freqq < freq.get(max1)) {
        max3 = max2;
        max2 = max1;
        max1 = key;
        
      } else if (max2 == null || freqq < freq.get(max2)) {
        max3 = max2;
        max2 = key;
      } else if (max3 == null || freqq < freq.get(max3)) {
        max3 = key;
      }
    }
    System.out.println(max1 * max2 * max3);
    sc.close();
  }

}
