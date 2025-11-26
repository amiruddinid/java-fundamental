import java.util.Scanner;

public class Veloz { //blueprint
  static String pabrik = "TMMIN";
  static int jumlahProduksi = 0;

  String warna;
  String noRangka;
  String noMesin;
  String type;
  int tahunProduksi;

  public String Produksi(String warna, String noRangka, String noMesin, String type, int tahunProduksi) {
    if(tahunProduksi < 2024){
      System.out.println("Veloz " + tahunProduksi + " sudah tidak di produksi");
      return "veloz " + tahunProduksi + " sudah tidak di produksi";
    }

    if(warna != "hitam" && warna != "putih"){
      System.out.println("Warna tidak ada");
      warna = "hitam";
    }

    this.warna = warna;
    this.noRangka = noRangka;
    this.noMesin = noMesin;
    this.type = type;
    this.tahunProduksi = tahunProduksi;
    jumlahProduksi++;

    return "mobil berhasil dibuat";
  }

  public static void main(String[] args) {
    Veloz mobil1 = new Veloz(); // blueprint

    Scanner scanner = new Scanner(System.in);
    System.out.println("Masukkan warna: ");
    String warna = scanner.nextLine();
    System.out.println("Masukkan no rangka: ");
    String noRangka = scanner.nextLine();
    System.out.println("Masukkan no mesin: ");
    String noMesin = scanner.nextLine();
    System.out.println("Masukkan type: ");
    String type = scanner.nextLine();
    System.out.println("Masukkan tahun produksi: ");
    int tahunProduksi = scanner.nextInt();

    String result = mobil1.Produksi(warna, noRangka, noMesin, type, tahunProduksi);

    System.out.println(result);
    System.out.println("Pabrik: " + Veloz.pabrik);
    System.out.println("Jumlah produksi: " + Veloz.jumlahProduksi);
    System.out.println("Warna: " + mobil1.warna);
    System.out.println("No rangka: " + mobil1.noRangka);
    System.out.println("No mesin: " + mobil1.noMesin);
    System.out.println("Type: " + mobil1.type);
    System.out.println("Tahun produksi: " + mobil1.tahunProduksi);

    scanner.close();
  }
}

