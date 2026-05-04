class SepedaListrik extends Kendaraan {

    SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(nama + " bergerak dengan tenaga listrik");
    }

    @Override
    void info() {
        System.out.println("Jenis: Sepeda Listrik");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " orang");
    }
}