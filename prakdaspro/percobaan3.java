import java.util.Scanner;

public class percobaan3 {
  static double hitungLaba(double saldo, int waktu) {
    if (waktu == 0) {
      return saldo;
    } else {
      return (1.11 * hitungLaba(saldo, waktu - 1));
    }
  } 

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Jumlah saldo awal: ");
    double saldoAwal = sc.nextDouble();
    System.out.print("Lamanya investasi: ");
    int lamaInvestasi = sc.nextInt();

    System.out.print("Jumlah saldo setelah " + lamaInvestasi + " tahun: ");
    System.out.print(hitungLaba(saldoAwal, lamaInvestasi));
  }
}
