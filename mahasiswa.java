public class mahasiswa {
    private String nama;
    private String nim;
    private dosen pembimbing; // Diubah ke 'dosen' kecil

    public mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    // METODE UNTUK MEMENUHI USER STORY #2 (Bagian 1: Pencatatan)
    public void setPembimbing(dosen dosen) { // Diubah ke 'dosen' kecil
        this.pembimbing = dosen;
    }

    // METODE UNTUK MEMENUHI USER STORY #2 (Bagian 2: Melihat)
    public void lihatDosenPembimbing() {
        if (this.pembimbing != null) {
            // Kita tetap memanggil getNama() dari class dosen
            System.out.println("INFO: Dosen pembimbing " + this.nama + " adalah " + this.pembimbing.getNama());
        } else {
            System.out.println("INFO: " + this.nama + " belum memiliki dosen pembimbing.");
        }
    }
    
    // Getter yang dibutuhkan
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }
}