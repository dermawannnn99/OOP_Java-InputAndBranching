import java.util.Scanner;

public class PotonganPembelianBeraksi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //BIkin objek dari class PotonganPembelian
        PotonganPembelian pembelian = new PotonganPembelian();
        
        // Tampilkan header
        pembelian.tampilkanHeader();
        
        //inputan total pembelian
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│              INPUT PEMBELIAN ANDA DISINI               │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.print("  Total Pembelian (Rp.) : ");
        double totalPembelian = input.nextDouble();
        
        //set total pembelian ke objek
        pembelian.setTotalPembelian(totalPembelian);
        
        //proses perhitungan
        pembelian.hitungPotongan();
        pembelian.hitungJumlahBayar();
        
        //tampilkan hasil
        pembelian.tampilkanHasil();
        
        input.close();
    }
}