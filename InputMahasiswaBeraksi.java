import java.util.Scanner;

public class InputMahasiswaBeraksi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //bikin objek dari class InputMahasiswa
        InputMahasiswa mahasiswa = new InputMahasiswa();
        
        //tampilkan header input
        mahasiswa.tampilkanHeaderInput();
        
        //inputan data mahasiswa
        System.out.print("  NPM                : ");
        String npm = input.nextLine();
        mahasiswa.setNpm(npm);
        
        System.out.print("  Nama Mahasiswa     : ");
        String nama = input.nextLine();
        mahasiswa.setNamaMahasiswa(nama);
        
        System.out.print("  Nilai Kehadiran    : ");
        double nilaiKehadiran = input.nextDouble();
        mahasiswa.setNilaiKehadiran(nilaiKehadiran);
        
        System.out.print("  Nilai Tugas        : ");
        double nilaiTugas = input.nextDouble();
        mahasiswa.setNilaiTugas(nilaiTugas);
        
        System.out.print("  Nilai UTS          : ");
        double nilaiUTS = input.nextDouble();
        mahasiswa.setNilaiUTS(nilaiUTS);
        
        System.out.print("  Nilai UAS          : ");
        double nilaiUAS = input.nextDouble();
        mahasiswa.setNilaiUAS(nilaiUAS);
        
        //proeses perhitungan
        mahasiswa.hitungNilaiAkhir();
        mahasiswa.tentukanGrade();
        
        //tampilkan hasil
        mahasiswa.tampilkanHasil();
        
        input.close();
    }
}