import java.util.ArrayList;
import java.util.List;

public class dosen { // Diubah ke 'dosen' kecil
    private String nama;
    private String nidn;
    private List<mahasiswa> mahasiswaBimbingan = new ArrayList<>(); 

    public dosen(String nama, String nidn) { // Diubah ke 'dosen' kecil
        this.nama = nama;
        this.nidn = nidn;
    }

    // METODE UNTUK MEMENUHI USER STORY #1
    public void tambahMahasiswaBimbingan(mahasiswa mhs) {
        this.mahasiswaBimbingan.add(mhs);
        System.out.println("INFO: " + mhs.getNama() + " berhasil menjadi bimbingan " + this.nama);
    }

    // Metode untuk US-003
    public void lihatDaftarBimbingan() {
        System.out.println("--- Daftar Bimbingan Dosen: " + this.nama + "---");
        for(mahasiswa mhs : this.mahasiswaBimbingan) {
            System.out.println("- " + mhs.getNama() + " (" + mhs.getNim() + ")");
        }
    }
    
    // Getter yang dibutuhkan
    public String getNama() {
        return nama;
    }
}