package sistemjasa_2410010010;

import CRUD.crud;

public class SistemJasa_2410010010 {

    public static void main(String[] args) {
        crud db = new crud();

       // 1. Tes SIMPAN (urutkan dari tabel induk ke tabel anak)
        // db.simpanKategori(1, "Prewedding Packages");
        // db.simpanBank(1, "Bank Mandiri");
        // db.simpanPaket(1, 1, "Crystal Package", "2 Photo 40x60cm + Cinematic Video", 6500000);
         db.simpanOrder(1, 1, "2026-11-25", "Renata Andriana", "Banjarmasin",
                        "08123456789", "6371012345670001", "renata@email.com", "12345",
                         "Outdoor", "Booking sesi pagi", "New");
         db.simpanPembayaran(1, 1, 1, "2026-11-25", 3250000, "Pembayaran DP 50%", "bukti_dp.jpg", "Lunas");
        
        // Contoh menambah data baru dengan ID 2
       // db.simpanKategori(2, "Graduation Packages");
      //  db.simpanBank(2, "Bank BCA");
      //  db.simpanPaket(2, 2, "Silver Wisuda", "Foto Studio + Cetak 10R", 1500000);

        // 2. Tes UBAH (hapus tanda // di bawah ini jika ingin mengetes update)
      //  db.ubahKategori(1, "Wedding Packages");
      // db.ubahPaket(1, 1, "Platinum Package", "Full Day Coverage", 5500000);
        
        

        // 3. Tes HAPUS (hapus tanda // di bawah ini jika ingin mengetes delete)
       //  db.deletePembayaran(1);
       //  db.deleteOrder(1);
    }
}