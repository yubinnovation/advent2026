import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Day2 {
  public static int distToNext(String path, char color) {
    int dist = 0;
    char[] pathArr = path.toCharArray();
    for (int i = 0; i < != color) {
      dist++;
    }
    return dist;
  }

  public static void main(String[] args) {
    String path = "";
    for (int i = 999; i > 0; i--) {
      path += "roygbv";
    }

    Scanner sc = new Scanner(path);
    System.out.println(sc.toString());
  }
}
