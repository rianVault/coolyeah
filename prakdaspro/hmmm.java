import java.util.Scanner;

public class hmmm {
  public static void main(String[] args) {
    double data[][] = new double[3][4];
    Scanner sc = new Scanner(System.in);

    for (int i = 0; i < data.length; i++) {
      System.out.println("Peserta ke-" + (i + 1));
      for (int j = 0; j < data[0].length - 1; j++) {
        System.out.print("  Masukkan nilai juri" + (j + 1) + ": " );
        data[i][j] = sc.nextDouble();
      }
      System.out.println();
    }

    for (int i = 0; i < data.length; i++) {
      for (int j = 0; j < data[0].length - 1; j++) {
        data[i][3] = data[i][3] + data[i][j];  
      }
      data[i][3] /= 3;
    }

    for (int i = 0; i < data.length; i++) {
      System.out.println("\nPeserta ke-" + (i + 1));
      for (int j = 0; j < data[0].length; j++) {
        if (j == 3) {
          System.out.println("  Rata-rata: " + data[i][j]);
        } else {
          System.out.println("  Nilai " + (j + 1) + ": " + data[i][j]);
        }
      }
    }
  }
}
