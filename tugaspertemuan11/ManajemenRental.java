import java.util.ArrayList;

public class ManajemenRental {
    private ArrayList<Kendaraan> daftarKendaraan;
    private ArrayList<Penyewaan> daftarPenyewaan;

    public ManajemenRental() {
        daftarKendaraan = new ArrayList<>();
        daftarPenyewaan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("Kendaraan " + k.getMerk() + " " + k.getModel() + " berhasil ditambahkan.");
    }

    public void sewaKendaraan(String merk, String model, String namaPenyewa) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getMerk().equalsIgnoreCase(merk) && k.getModel().equalsIgnoreCase(model)) {
                if (k.isTersedia()) {
                    k.sewa(); 
                    Penyewaan sewaBaru = new Penyewaan(namaPenyewa, k);
                    daftarPenyewaan.add(sewaBaru); 
                    System.out.println(namaPenyewa + " berhasil menyewa " + k.getMerk() + " " + k.getModel());
                    return;
                } else {
                    System.out.println("Maaf, " + k.getMerk() + " " + k.getModel() + " sedang disewa.");
                    return;
                }
            }
        }
        System.out.println("Kendaraan " + merk + " " + model + " tidak ditemukan.");
    }

    public void tampilkanKendaraanTersedia() {
        System.out.println("\n--- DAFTAR KENDARAAN TERSEDIA ---");
        int count = 0;
        for (Kendaraan k : daftarKendaraan) {
            if (k.isTersedia()) {
                System.out.println(k.getDetailInfo());
                System.out.println("---------------------------------");
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Tidak ada kendaraan yang tersedia saat ini.");
        }
    }

    public void tampilkanDaftarPenyewa() {
        System.out.println("\n--- DAFTAR PENYEWA AKTIF ---");
        if (daftarPenyewaan.isEmpty()) {
            System.out.println("Belum ada penyewa aktif.");
            return;
        }
        
        for (Penyewaan p : daftarPenyewaan) {
            System.out.println("Nama Penyewa: " + p.getNamaPenyewa());
            System.out.println("Kendaraan yang Disewa:");
            System.out.println(p.getKendaraan().getDetailInfo());
            System.out.println("---------------------------------");
        }
    }
}