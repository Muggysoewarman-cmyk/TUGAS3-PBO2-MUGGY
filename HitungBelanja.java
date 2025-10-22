import java.io.DataInputStream;
import java.io.IOException;

public class HitungBelanja {
    public static void main(String[] args) throws IOException {
        DataInputStream input = new DataInputStream(System.in);

        // Input data pembeli
        System.out.print("Nama: ");
        String nama = input.readLine();

        System.out.print("Total Belanja: ");
        double totalBelanja = Double.parseDouble(input.readLine());

        System.out.print("Diskon (%): ");
        double diskon = Double.parseDouble(input.readLine());

        // Hitung total setelah diskon
        double potongan = totalBelanja * diskon / 100;
        double totalBayar = totalBelanja - potongan;

        System.out.print("Bayar: ");
        double bayar = Double.parseDouble(input.readLine());

        // Hitung kembalian
        double kembalian = bayar - totalBayar;

        // Tampilkan hasil
        System.out.println("\n=== STRUK PEMBELANJAAN ===");
        System.out.println("Nama Pembeli : " + nama);
        System.out.println("Total Belanja: Rp" + totalBelanja);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Potongan     : Rp" + potongan);
        System.out.println("Total Bayar  : Rp" + totalBayar);
        System.out.println("Bayar        : Rp" + bayar);
        System.out.println("Kembalian    : Rp" + kembalian);
    }
}