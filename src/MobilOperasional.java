class MobilOperasional extends Kendaraan {

    MobilOperasional(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(nama + " digunakan untuk operasional kampus");
    }

    @Override
    void info() {
        System.out.println("Jenis: Mobil Operasional");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " orang");
    }
}