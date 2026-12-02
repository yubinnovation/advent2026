// DAY 1: Find the 3 most common IDs in the list

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Day1 {
  public static int[] top3(ArrayList<Integer> ids, ArrayList<Integer> freq) {
    int[] returnArr = new int[3];
    for (int loops = 0; loops < 3; loops++) {
      int greatest = freq.get(0).intValue();
      int ind = 0;
      for (int i = 0; i < freq.size(); i++) {
        if (freq.get(i).compareTo(greatest) > 0) {
          greatest = freq.get(i).intValue();
          ind = i;
        }
      }
      returnArr[loops] = ids.get(ind).intValue();
      ids.remove(ind);
      freq.remove(ind);
    }
    return returnArr;
  }

  public static int[] bottom3(ArrayList<Integer> ids, ArrayList<Integer> freq) {
    int[] returnArr = new int[3];
    for (int loops = 0; loops < 3; loops++) {
      int least = freq.get(0).intValue();
      int ind = 0;
      for (int i = 0; i < freq.size(); i++) {
        if (freq.get(i).compareTo(least) < 0) {
          least = freq.get(i).intValue();
          ind = i;
        }
      }
      returnArr[loops] = ids.get(ind).intValue();
      ids.remove(ind);
      freq.remove(ind);
    }
    return returnArr;
  }

  public static void main(String[] args) {
    ArrayList<Integer> IDs = new ArrayList<Integer>();
    ArrayList<Integer> Freq = new ArrayList<Integer>();

    try {
      File text = new File("Day1Text.txt");
      Scanner sc = new Scanner(text);

      while (sc.hasNextLine() && sc.hasNextInt()) {
        sc.nextLine();
        int nextNum = sc.nextInt();
        if (IDs.indexOf(nextNum) == -1) {
          IDs.add(Integer.valueOf(nextNum));
          Freq.add(Integer.valueOf(1));
        }
        else {
          Freq.set(IDs.indexOf(nextNum), Freq.get(IDs.indexOf(nextNum)) + 1);
        }
      }
    }
    catch (FileNotFoundException e) {
      System.out.println("FileNotFoundException");
    }

    int[] answer = top3(IDs, Freq);
    System.out.println(Arrays.toString(answer));
    System.out.println("PRODUCT: " + (answer[0] * answer[1] * answer[2]));

    int[] answer2 = bottom3(IDs, Freq);
    System.out.println("\n" + Arrays.toString(answer2));
    System.out.println("PRODUCT: " + (answer2[0] * answer2[1] * answer2[2]));
  }
}
