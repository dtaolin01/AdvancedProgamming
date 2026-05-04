public class Main {
    public static void main(String[] args) {

        Kendaraan[] daftarKendaraan = new Kendaraan[4];

        daftarKendaraan[0] = new BusKampus("Bus Kampus A", 40);
        daftarKendaraan[1] = new MobilOperasional("Mobil Operasional B", 5);
        daftarKendaraan[2] = new SepedaListrik("Sepeda Listrik C", 2);

        // Anonymous Class
        daftarKendaraan[3] = new Kendaraan("Kendaraan Khusus", 10) {
            @Override
            void bergerak() {
                System.out.println(nama + " digunakan untuk acara khusus");
            }

            @Override
            void info() {
                System.out.println("Jenis: Kendaraan Khusus (Anonymous)");
                System.out.println("Nama: " + nama);
                System.out.println("Kapasitas: " + kapasitas + " orang");
            }
        };

        // Perulangan
        for (int i = 0; i < daftarKendaraan.length; i++) {
            System.out.println("=== Kendaraan ke-" + (i + 1) + " ===");
            daftarKendaraan[i].info();
            daftarKendaraan[i].bergerak();
            System.out.println();
        }
    }
}