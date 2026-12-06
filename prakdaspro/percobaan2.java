import java.util.Scanner;

public class percobaan2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("input bilangan: ");
    int x = sc.nextInt();
    System.out.print("input pangkat: ");
    int y = sc.nextInt();

    System.out.println(hitungPangkat(x, y));
    sc.close();
  }
  
  static int hitungPangkat(int x, int y) {
    if (y == 0) {
      System.out.print("1 = ");
      return 1;
    } else {
      System.out.print(x + "x");
      return (x * hitungPangkat(x, y - 1));
    }
  }
}
