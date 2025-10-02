import java.util.Scanner;

public class IndeksMassaTubuhBeraksi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //bikin objek dari class IndeksMassaTubuh
        IndeksMassaTubuh imt = new IndeksMassaTubuh();
        
        //menampilkan header
        imt.tampilkanHeader();
        
        //inputan data
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                      INPUT DATA                        │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.print("  Nama Lengkap       : ");
        String nama = input.nextLine();
        imt.setNama(nama);
        
        System.out.print("  Berat Badan (kg)   : ");
        double beratBadan = input.nextDouble();
        imt.setBeratBadan(beratBadan);
        
        System.out.print("  Tinggi Badan (cm)  : ");
        double tinggiBadanCm = input.nextDouble();
        
        //ni mkonversinya tinggi badan dari cm ke meter
        double tinggiBadanMeter = tinggiBadanCm / 100;
        imt.setTinggiBadan(tinggiBadanMeter);
        
        //proses perhitungan
        imt.hitungIMT();
        imt.tentukanKriteria();
        
        //tampilkan hasil
        imt.tampilkanHasil();
        
        input.close();
    }
}