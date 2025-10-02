public class IndeksMassaTubuh {
    //atribut
    private String nama;
    private double beratBadan; // dalam kg
    private double tinggiBadan; // dalam meter
    private double nilaiIMT;
    private String kriteria;
    
    //konstruktor
    public IndeksMassaTubuh() {
        this.nama = "";
        this.beratBadan = 0.0;
        this.tinggiBadan = 0.0;
        this.nilaiIMT = 0.0;
        this.kriteria = "";
    }
    
    //setter
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setBeratBadan(double beratBadan) {
        this.beratBadan = beratBadan;
    }
    
    public void setTinggiBadan(double tinggiBadan) {
        this.tinggiBadan = tinggiBadan;
    }
    
    //getter
    public String getNama() {
        return nama;
    }
    
    public double getBeratBadan() {
        return beratBadan;
    }
    
    public double getTinggiBadan() {
        return tinggiBadan;
    }
    
    public double getNilaiIMT() {
        return nilaiIMT;
    }
    
    public String getKriteria() {
        return kriteria;
    }
    
    //method untuk menghitung IMT
    public void hitungIMT() {
        nilaiIMT = beratBadan / (tinggiBadan * tinggiBadan);
    }
    
    //method untuk menentukan kriteria berdasarkan nilai IMT
    public void tentukanKriteria() {
        if (nilaiIMT < 18.4) {
            kriteria = "Berat Badan Kurang";
        } else if (nilaiIMT >= 18.5 && nilaiIMT <= 24.9) {
            kriteria = "Berat Badan Ideal";
        } else if (nilaiIMT >= 25 && nilaiIMT <= 29.9) {
            kriteria = "Berat Badan Lebih";
        } else if (nilaiIMT >= 30 && nilaiIMT <= 39.9) {
            kriteria = "Gemuk";
        } else if (nilaiIMT >= 40) {
            kriteria = "Sangat Gemuk";
        }
    }
    
    //method untuk menampilkan header
    public void tampilkanHeader() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║         PROGRAM PENGHITUNG INDEKS MASSA TUBUH          ║");
        System.out.println("║                        (IMT/BMI)                       ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                   TABEL KRITERIA IMT                   │");
        System.out.println("├────────────────────────────────┬───────────────────────┤");
        System.out.println("│         Nilai IMT              │       Kriteria        │");
        System.out.println("├────────────────────────────────┼───────────────────────┤");
        System.out.println("│      18,4 ke bawah             │  Berat Badan Kurang   │");
        System.out.println("│      18,5 - 24,9               │  Berat Badan Ideal    │");
        System.out.println("│      25 - 29,9                 │  Berat Badan Lebih    │");
        System.out.println("│      30 - 39,9                 │  Gemuk                │");
        System.out.println("│      40 ke atas                │  Sangat Gemuk         │");
        System.out.println("└────────────────────────────────┴───────────────────────┘");
        System.out.println();
        System.out.println("              Rumus: IMT = Berat (kg) / Tinggi² (m)");
        System.out.println();
    }
    
    //method untuk menampilkan hasil
    public void tampilkanHasil() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    HASIL PERHITUNGAN                   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                      DATA DIRI                         │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.printf("│  Nama              : %-33s │%n", nama);
        System.out.printf("│  Berat Badan       : %-30.1f kg │%n", beratBadan);
        System.out.printf("│  Tinggi Badan      : %-30.2f m  │%n", tinggiBadan);
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│                   HASIL ANALISIS                       │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.printf("│  Nilai IMT         : %-33.2f │%n", nilaiIMT);
        System.out.printf("│  Kriteria          : %-33s │%n", kriteria);
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        // Saran kesehatan berdasarkan kriteria
        tampilkanSaran();
    }
    
    // Method untuk menampilkan saran kesehatan
    private void tampilkanSaran() {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                    SARAN KESEHATAN                     │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        
        if (nilaiIMT < 18.4) {
            System.out.println("│Berat badan Anda kurang!                                │");
            System.out.println("│  - Tingkatkan asupan kalori bergizi                    │");
            System.out.println("│  - Konsumsi makanan tinggi protein                     │");
            System.out.println("│  - Konsultasi dengan ahli gizi                         │");
        } else if (nilaiIMT >= 18.5 && nilaiIMT <= 24.9) {
            System.out.println("│Selamat! Berat badan Anda ideal!                        │");
            System.out.println("│  - Pertahankan pola makan sehat                        │");
            System.out.println("│  - Rutin berolahraga                                   │");
            System.out.println("│  - Istirahat yang cukup                                │");
        } else if (nilaiIMT >= 25 && nilaiIMT <= 29.9) {
            System.out.println("│Berat badan Anda berlebih!                              │");
            System.out.println("│  - Kurangi asupan kalori                               │");
            System.out.println("│  - Tingkatkan aktivitas fisik                          │");
            System.out.println("│  - Hindari makanan tinggi gula dan lemak               │");
        } else if (nilaiIMT >= 30 && nilaiIMT <= 39.9) {
            System.out.println("│Anda mengalami obesitas!                                │");
            System.out.println("│  - Konsultasi dengan dokter                            │");
            System.out.println("│  - Program diet teratur                                │");
            System.out.println("│  - Olahraga minimal 30 menit/hari                      │");
        } else if (nilaiIMT >= 40) {
            System.out.println("│Obesitas tingkat tinggi!                                │");
            System.out.println("│  - Segera konsultasi dengan dokter                     │");
            System.out.println("│  - Diperlukan program penurunan berat badan            │");
            System.out.println("│  - Pemeriksaan kesehatan menyeluruh                    │");
        }
        
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
    }
}