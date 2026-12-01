import java.util.Scanner;

public class Internet07 {
  public static void main(String[] args) {
    double[] hasilUji = new double[5];
    Scanner sc = new Scanner(System.in);
    int jumlahGagal = 0;

    for (int i = 0; i < 5; i++) {
      System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
      hasilUji[i] = sc.nextDouble();
      if (hasilUji[i] == 0) {
        jumlahGagal++;
      }
    }
    
    double rataRata = hitungRataRta(hasilUji, jumlahGagal);

    System.out.println("Rata rata: " + rataRata);
    System.out.println("Kelayakan: " + kelayakan(rataRata));

    sc.close();
  }

  public static double hitungRataRta(double[] hasilUji, int jumlahGagal) {
    double total = 0;
    int jumlahBerhasil = hasilUji.length - jumlahGagal;

    for (int i = 0; i < hasilUji.length; i++) {
      total += hasilUji[i];
    }

    if (jumlahBerhasil == 0) {
      return 0;
    }

    return total / jumlahBerhasil;
  }

  public static String kelayakan(double rataRata) {
    String pesan = "";

    if (rataRata >= 20) {
      pesan = "Layak";
    } else {
      pesan = "Tidak layak";
    }

    return pesan;
  }
}
