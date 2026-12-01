import java.util.Scanner;

public class pegawai_07 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int jumlahPegawai;

    System.out.print("Masukkan jumlah pegawai: ");
    jumlahPegawai = sc.nextInt();
    sc.nextLine();
    int dataJamKaryawan[][] = new int[jumlahPegawai][5];
    String dataNamaKaryawan[] = new String[jumlahPegawai];

    for (int i = 0; i < dataNamaKaryawan.length; i++) {
      System.out.println("Pegawai " + (i + 1));
      System.out.print("  Masukkan nama: ");
      dataNamaKaryawan[i] = sc.nextLine();
      for (int j = 0; j < dataJamKaryawan[i].length; j++) {
          System.out.print("  Masukkan hari ke-" + (j + 1) + ": ");
          dataJamKaryawan[i][j] = sc.nextInt();
      }  
      sc.nextLine();
    }

    System.out.println("======================================");
    
    for (int i = 0; i < dataJamKaryawan.length; i++) {
      System.out.println("Nama karyawan: " + dataNamaKaryawan[i]);
      for (int j = 0; j < dataJamKaryawan[i].length; j++) {
        System.out.println("  Hari " + (i + 1) + ": " + dataJamKaryawan[i][j]);
      }
    }
    
    int[] terbanyakPerKaryawan = cariJamTerbanyak(dataJamKaryawan, dataNamaKaryawan);
    String[] statusLembur = tentukanStatusLembur(dataJamKaryawan);
    
    System.out.println("======================================");

    for (int i = 0; i < terbanyakPerKaryawan.length; i++) {
      System.out.println("Nama: " + dataNamaKaryawan[i] + " | Jam terbanyak: " + terbanyakPerKaryawan[i] + " | Status: " + statusLembur[i]);
    }

  }

  public static int[] cariJamTerbanyak(int[][] dataJamKaryawan, String[] dataNamaKaryawan) {
    int jumlahTerbanyak = 0;
    int[] jumlahTerbanyakPerkaryawan = new int[dataNamaKaryawan.length];
    for (int i = 0; i < dataJamKaryawan.length; i++) {
      for (int j = 0; j < dataJamKaryawan[i].length; j++) {
        if (dataJamKaryawan[i][j] > jumlahTerbanyak) {
          jumlahTerbanyak = dataJamKaryawan[i][j];
        }
      }
      jumlahTerbanyakPerkaryawan[i] = jumlahTerbanyak;
      jumlahTerbanyak = 0;
    }
    return jumlahTerbanyakPerkaryawan;
  }

  public static String[] tentukanStatusLembur(int[][] dataJamKaryawan) {
    int jumlahSementara = 0;
    int[] jamPerKaryawan = new int[dataJamKaryawan.length];
    String[] statusLembur = new String[dataJamKaryawan.length];
    for (int i = 0; i < dataJamKaryawan.length; i++) {
      for (int j = 0; j < dataJamKaryawan[i].length; j++) {
        jumlahSementara += dataJamKaryawan[i][j];
      }
      jamPerKaryawan[i] = jumlahSementara;
      jumlahSementara = 0;
    }

    for (int i = 0; i < jamPerKaryawan.length; i++) {
      if (jamPerKaryawan[i] > 40) {
        statusLembur[i] = "Lembur";
      } else {
        statusLembur[i] = "Tidak lembur";
      }
    }

    return statusLembur;
  }
}
