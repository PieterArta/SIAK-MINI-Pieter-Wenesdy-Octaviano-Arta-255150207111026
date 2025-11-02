public class main { 
    public static void main(String[] args) {
        // Setup objek
        dosen pakBudi = new dosen("Dr. Budi", "112233");
        mahasiswa ani = new mahasiswa("Ani", "2024001"); 
        mahasiswa tono = new mahasiswa("Tono", "2024002"); 

        System.out.println("=== DEMO SPRINT 1 ===");

        // Menjalankan skenario User Story #1
        System.out.println("\n**Skenario 1: Dosen Menambah Bimbingan**");
        pakBudi.tambahMahasiswaBimbingan(ani);
        pakBudi.tambahMahasiswaBimbingan(tono);

        // Menjalankan skenario User Story #2
        System.out.println("\n**Skenario 2: Mahasiswa Mencatat & Melihat Pembimbing**");
        ani.setPembimbing(pakBudi);
        tono.setPembimbing(pakBudi);

        // Verifikasi hasil
        System.out.println("\n--- HASIL AKHIR ---");
        pakBudi.lihatDaftarBimbingan();
        ani.lihatDosenPembimbing();
        tono.lihatDosenPembimbing();
    }
}