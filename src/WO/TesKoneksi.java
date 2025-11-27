package WO;

import java.sql.Connection;

public class TesKoneksi {
    public static void main(String[] args) {
        Connection conn = KoneksiDB.getKoneksi();
        if (conn != null) {
            System.out.println("Tes koneksi: BERHASIL!");
        } else {
            System.out.println("Tes koneksi: GAGAL!");
        }
    }
}
