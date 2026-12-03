import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;

public class Day2 {
  public static int distToNext(char[] path, int index, char color) {
    int dist = 1;
    for (int i = index + 1; i < path.length && path[i] != color; i++) {
      dist++;
    }
    return dist;
  }

  public static int[] convertToIntArr(char[] array) {
    int[] newArr = new int[array.length];
    for (int i = 0; i < array.length; i++) {
      if (array[i] == 'r') newArr[i] = 1;
      if (array[i] == 'o') newArr[i] = 6;
      if (array[i] == 'y') newArr[i] = 5;
      if (array[i] == 'g') newArr[i] = 4;
      if (array[i] == 'b') newArr[i] = 3;
      if (array[i] == 'v') newArr[i] = 2;
    }
    return newArr;
  }

  public static char[] convertToCharArr(int[] array) {
    char[] newArr = new char[array.length];
    for (int i = 0; i < array.length; i++) {
      if (array[i] == 1) newArr[i] = 'r';
      if (array[i] == 6) newArr[i] = 'o';
      if (array[i] == 5) newArr[i] = 'y';
      if (array[i] == 4) newArr[i] = 'g';
      if (array[i] == 3) newArr[i] = 'b';
      if (array[i] == 2) newArr[i] = 'v';
    }
    return newArr;
  }

  public static char[] rearrange(char[] dir) {
      int[] intArr = convertToIntArr(dir);
      Arrays.sort(intArr);
      return convertToCharArr(intArr);
    }

  public static void main(String[] args) {
    String path = "";
    for (int i = 9999; i > 0; i--) {
      path += "roygbv";
    }
    char[] pathArr = path.toCharArray();
    int i = 0;
    int total = 0;

    try {
      Scanner sc = new Scanner(new File("Day2Text.txt"));
      char[] directions = sc.next().toCharArray();
      // directions = rearrange(directions);
      // ^ Uncomment for Part 2
      for (int j = 0; j < directions.length; j++) {
        i += distToNext(pathArr, i, directions[j]);
      }
    }
    catch (FileNotFoundException e) {
      System.out.println("");
    }

    System.out.println("DISTANCE TRAVELED: " + i);
  }
}
