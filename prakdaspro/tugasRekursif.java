import java.util.Scanner;

public class tugasRekursif {
  static Scanner sc = new Scanner(System.in);

  static int jumlahRekursif(int n) {
    if (n == 0) {
      return 0;
    } else {
      System.out.print("Masukkan angka ke-" + n + ": ");
      int angka = sc.nextInt();
      return angka + jumlahRekursif(n - 1);
    }
  }

  static int jumlahIteratif(int n) {
    int total = 0;
    for (int i = n; i >= 1; i--) {
      System.out.print("Masukkan angka ke-" + i + ": ");
      total += sc.nextInt();
    }
    return total;
  }

  public static void main(String[] args) {
    System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
    int jumlahAngka = sc.nextInt();

    int total = jumlahRekursif(jumlahAngka);
    System.out.println("Total dari " + jumlahAngka + " angka yang dimasukkan adalah: " + total);
  }
}