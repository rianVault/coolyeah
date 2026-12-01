import java.util.Scanner;

public class nilaiMhs07 {
  public static void main(String[] args) {
    boolean tambahMahasiswa = true;
    int jumlahMahasiswa = 1;
    Scanner sc = new Scanner(System.in);

    while (tambahMahasiswa) {
      System.out.print("Tambah mahasiswa? (y/n): ");
      String status = sc.nextLine();
      if (status.equalsIgnoreCase("y")) {
        jumlahMahasiswa++;
      } else if (status.equalsIgnoreCase("n")) {
        tambahMahasiswa = false;
      }
    }

    String[] namaMahasiswa = new String[jumlahMahasiswa];
    int[][] nilaiMahasiswa = new int[jumlahMahasiswa][8];
    String[] nilaiNilai = { "kuis", "UTS", "UAS", "tugas 1", "tugas 2", "tugas 3", "tugas 4", "tugas 5" };

    for (int i = 0; i < nilaiMahasiswa.length; i++) {
      System.out.print("Masukkan nama: ");
      namaMahasiswa[i] = sc.nextLine();
      for (int j = 0; j < nilaiMahasiswa[i].length; j++) {
        System.out.print("  Masukkan " + nilaiNilai[j] + ": ");
        nilaiMahasiswa[i][j] = sc.nextInt();
        
        if (nilaiMahasiswa[i][j] < 0 || nilaiMahasiswa[i][j] > 100) {
          j--;
          System.out.println("    Nilai harus rentang 0 - 100!");
        }
      }
      sc.nextLine();
    }

    int nilai = 0;
    double[] rataRata = new double[jumlahMahasiswa];

    for (int i = 0; i < nilaiMahasiswa.length; i++) {
      for (int j = 3; j < nilaiMahasiswa[0].length; j++) {
        nilai += nilaiMahasiswa[i][j];
      }
      rataRata[i] = (double) nilai / 5;
      nilai = 0;
    }

    double[] nilaiAkhir = hitungNilaiAkhir(jumlahMahasiswa, nilaiMahasiswa, rataRata);
    String[] tentukanStatus = tentukanStatus(nilaiAkhir);

    for (int i = 0; i < nilaiAkhir.length; i++) {
      System.out.println(namaMahasiswa[i] + " | Nilai akhir: " + nilaiAkhir[i] + " | Status: " + tentukanStatus[i]);
    }

    int jumlahLulus = 0;

    for (int i = 0; i < tentukanStatus.length; i++) {
      if (nilaiAkhir[i] > 50) {
        jumlahLulus++;
      }
    }

    int jumlahTidakLulus = jumlahMahasiswa - jumlahLulus;

    System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
    System.out.println("Jumlah lulus       : " + jumlahLulus);
    System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

    sc.close();
  }

  public static double[] hitungNilaiAkhir(int jumlahMahasiswa,int nilaiMahasiswa[][], double[] rataRata) {
    double[] nilaiAkhir = new double[jumlahMahasiswa];
    for (int i = 0; i < nilaiMahasiswa.length; i++) {
      for (int j = 0; j < 4; j++) {
        if (j == 0) {
          nilaiAkhir[i] += (0.35 * nilaiMahasiswa[i][j]);
        } else if (j == 1) {
          nilaiAkhir[i] += (0.15 * nilaiMahasiswa[i][j]);
        } else if (j == 2) {
          nilaiAkhir[i] += (0.3 * nilaiMahasiswa[i][j]);
        } else if (j == 3) {
          nilaiAkhir[i] += (0.2 * rataRata[i]);
        }
      }
    }

    return nilaiAkhir;
  }

  public static String[] tentukanStatus(double[] nilaiAkhir) {
    String[] tentukanStatus = new String[nilaiAkhir.length];
    for (int i = 0; i < nilaiAkhir.length; i++) {
      if (nilaiAkhir[i] > 50) {
        tentukanStatus[i] = "Lulus";
      } else {
        tentukanStatus[i] = "Tidak lulus";
      }
    }

    return tentukanStatus;
  }
}
