package Mobil;


class Mobil {
    String merk;
    String model;
    int tahunPembuatan;

    // Method untuk menampilkan informasi mobil
    void infoMobil() {
        System.out.println("Merk: " + merk);
        System.out.println("Model: " + model);
        System.out.println("Tahun Pembuatan: " + tahunPembuatan);
    }

}

public class main {
    public static void main(String[] args) {
        // Membuat objek buku1 dari class Buku
        Mobil mobil1 = new Mobil();
        mobil1.merk = "Toyota Supra";
        mobil1.model = "Tesla";
        mobil1.tahunPembuatan = 2018;
        
        Mobil mobil2 = new Mobil();
        mobil2.merk = "Porsche";
        mobil2.model = "Ferarri";
        mobil2.tahunPembuatan = 2020;
        
        // Menampilkan informasi mobil
        mobil1.infoMobil();
        
        //menampilkan informasi mobil
        mobil2.infoMobil();
    }
}