public class InputMahasiswa {
    //atribut
    private String npm;
    private String namaMahasiswa;
    private double nilaiKehadiran;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;
    private double nilaiAkhir;
    private char grade;
    private String keterangan;
    
    //konstruktor
    public InputMahasiswa() {
        this.npm = "";
        this.namaMahasiswa = "";
        this.nilaiKehadiran = 0.0;
        this.nilaiTugas = 0.0;
        this.nilaiUTS = 0.0;
        this.nilaiUAS = 0.0;
        this.nilaiAkhir = 0.0;
        this.grade = '-';
        this.keterangan = "";
    }
    
    public void setNpm(String npm) {
        this.npm = npm;
    }
    
    public void setNamaMahasiswa(String namaMahasiswa) {
        this.namaMahasiswa = namaMahasiswa;
    }
    
    public void setNilaiKehadiran(double nilaiKehadiran) {
        this.nilaiKehadiran = nilaiKehadiran;
    }
    
    public void setNilaiTugas(double nilaiTugas) {
        this.nilaiTugas = nilaiTugas;
    }
    
    public void setNilaiUTS(double nilaiUTS) {
        this.nilaiUTS = nilaiUTS;
    }
    
    public void setNilaiUAS(double nilaiUAS) {
        this.nilaiUAS = nilaiUAS;
    }
    
    public String getNpm() {
        return npm;
    }
    
    public String getNamaMahasiswa() {
        return namaMahasiswa;
    }
    
    public double getNilaiAkhir() {
        return nilaiAkhir;
    }
    
    public char getGrade() {
        return grade;
    }
    
    public String getKeterangan() {
        return keterangan;
    }
    
    //metod untuk menghitung nilai akhir
    public void hitungNilaiAkhir() {
        nilaiAkhir = (0.10 * nilaiKehadiran) + (0.20 * nilaiTugas) + 
                     (0.30 * nilaiUTS) + (0.40 * nilaiUAS);
    }
    
    //method untuk menentukan grade dan keterangan
    public void tentukanGrade() {
        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) {
            grade = 'A';
            keterangan = "ISTIMEWA";
        } else if (nilaiAkhir >= 66 && nilaiAkhir < 76) {
            grade = 'B';
            keterangan = "BAIK";
        } else if (nilaiAkhir >= 56 && nilaiAkhir < 66) {
            grade = 'C';
            keterangan = "CUKUP";
        } else if (nilaiAkhir >= 46 && nilaiAkhir < 56) {
            grade = 'D';
            keterangan = "KURANG";
        } else if (nilaiAkhir >= 0 && nilaiAkhir < 46) {
            grade = 'E';
            keterangan = "KURANG SEKALI";
        }
    }
    
    //methpd untuk menampilkan header input
    public void tampilkanHeaderInput() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        SISTEM PENILAIAN MAHASISWA FASILKOM             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│              INPUT DATA MAHASISWA  DISINI              │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
    }
    
    //method untuk menampilkan hasil
    public void tampilkanHasil() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                HASIL PENILAIAN MAHASISWA               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                    DATA MAHASISWA                      │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.printf("│  NPM Mahasiswa     : %-33s │%n", npm);                     //pemanis agar lebih rapih
        System.out.printf("│  Nama Mahasiswa    : %-33s │%n", namaMahasiswa);
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.printf("│  Nilai Rata-rata   : %-33.2f │%n", nilaiAkhir);
        System.out.printf("│  Grade             : %-33c │%n", grade);
        System.out.printf("│  Keterangan        : %-33s │%n", keterangan);
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("                     Terima kasih... >_<");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}