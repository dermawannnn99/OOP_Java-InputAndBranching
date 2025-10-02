public class PotonganPembelian {
    //atribut yg digunakan
    private double totalPembelian;
    private double besarPotongan;
    private double jumlahBayar;
    private double persenPotongan;
    
    //konstruktor
    public PotonganPembelian() {
        this.totalPembelian = 0.0;
        this.besarPotongan = 0.0;
        this.jumlahBayar = 0.0;
        this.persenPotongan = 0.0;
    }
    
    //setter
    public void setTotalPembelian(double totalPembelian) {
        this.totalPembelian = totalPembelian;
    }
    
    //getter
    public double getTotalPembelian() {
        return totalPembelian;
    }
    
    public double getBesarPotongan() {
        return besarPotongan;
    }
    
    public double getJumlahBayar() {
        return jumlahBayar;
    }
    
    public double getPersenPotongan() {
        return persenPotongan;
    }
    
    //method untuk menghitung potongan
    public void hitungPotongan() {
        if (totalPembelian < 50000) {
            persenPotongan = 5.0;
            besarPotongan = totalPembelian * 0.05;
        } else {
            persenPotongan = 20.0;
            besarPotongan = totalPembelian * 0.20;
        }
    }
    
    //method untuk menghitung jumlah yang harus dibayar
    public void hitungJumlahBayar() {
        jumlahBayar = totalPembelian - besarPotongan;
    }
    
    //method untuk menampilkan header
    public void tampilkanHeader() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          PROGRAM PERHITUNGAN POTONGAN HARGA            ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                  KETENTUAN POTONGAN                    │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│  • Pembelian kurang dari Rp. 50.000  → Potongan 5%     │");
        System.out.println("│  • Pembelian lebih dari  Rp. 50.000  → Potongan 20%    │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
    }
    
    //method untuk menampilkan hasil
    public void tampilkanHasil() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    HASIL PERHITUNGAN                   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐"); //pemanis
        System.out.printf("│  Total Pembelian          : Rp. %,-20.0f │%n", totalPembelian);
        System.out.printf("│  Potongan (%,.0f%%)           : Rp. %,-20.0f │%n", persenPotongan, besarPotongan);
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.printf("│  Jumlah yang Harus Dibayar: Rp. %,-20.0f │%n", jumlahBayar);
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        //informasi tambahan
        if (persenPotongan == 5.0) {
            System.out.println("Info: Belanja Rp. 50.000 atau lebih untuk potongan 20%!");
        } else {
            System.out.println("Selamat! Anda mendapat potongan maksimal 20%");
        }
        
        System.out.println();
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("          Terima kasih atas pembelian nya, aw!");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}