class BusKampus extends Kendaraan {

    BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(nama + " berjalan mengangkut mahasiswa");
    }

    @Override
    void info() {
        System.out.println("Jenis: Bus Kampus");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " orang");
    }
}