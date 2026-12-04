package CRUD;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.Statement;

public class crud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String database = "jdbc:mysql://localhost/jasa_2410010010";

    public crud() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(this.database, this.user, this.pass);
            System.out.println("Database berhasil dihubungkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== 1. TABEL KATEGORI_PAKET ====================
    public void simpanKategori(int id, String namaKategori) {
        try {
            String sql = "INSERT INTO kategori_paket (id_kategori, nm_kategori) VALUES (?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, namaKategori);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kategori berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKategori(int id, String namaKategori) {
        try {
            String sql = "UPDATE kategori_paket SET nm_kategori=? WHERE id_kategori=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setString(1, namaKategori);
            perintah.setInt(2, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kategori berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void deleteKategori(int id) {
        try {
            String sql = "DELETE FROM kategori_paket WHERE id_kategori=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kategori berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== 2. TABEL PAKET ====================
    public void simpanPaket(int id, int idKategori, String namaPaket, String deskripsi, double harga) {
        try {
            String sql = "INSERT INTO paket (id_paket, id_kategori, nm_paket, deskripsi_paket, harga_paket) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setInt(2, idKategori);
            perintah.setString(3, namaPaket);
            perintah.setString(4, deskripsi);
            perintah.setDouble(5, harga);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data paket berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanPaketStatement(int id, int idKategori, String namaPaket, String deskripsi, double harga) {
        try {
            String sql = "INSERT INTO paket (id_paket, id_kategori, nm_paket, deskripsi_paket, harga_paket) VALUES ('"
                    + id + "', '" + idKategori + "', '" + namaPaket + "', '" + deskripsi + "', '" + harga + "')";
            java.sql.Statement perintah = this.koneksi.createStatement();
            perintah.executeUpdate(sql);
            JOptionPane.showMessageDialog(null, "Data paket berhasil disimpan (Statement dari dbCRUD)");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPaket(int id, int idKategori, String namaPaket, String deskripsi, double harga) {
        try {
            String sql = "UPDATE paket SET id_kategori=?, nm_paket=?, deskripsi_paket=?, harga_paket=? WHERE id_paket=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, idKategori);
            perintah.setString(2, namaPaket);
            perintah.setString(3, deskripsi);
            perintah.setDouble(4, harga);
            perintah.setInt(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data paket berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void deletePaket(int id) {
        try {
            String sql = "DELETE FROM paket WHERE id_paket=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data paket berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== 3. TABEL ORDER ====================
    public void simpanOrder(int id, int idPaket, String tglOrder, String nmPelanggan, String alamat,
                            String nohp, String noktp, String email, String password,
                            String lokasi, String deskripsiOrder, String statusOrder) {
        try {
            String sql = "INSERT INTO `order` (id_order, id_paket, tgl_order, nm_pelanggan, alamat, nohp, noktp, email, password, lokasi, deskripsi_order, status_order) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setInt(2, idPaket);
            perintah.setString(3, tglOrder);
            perintah.setString(4, nmPelanggan);
            perintah.setString(5, alamat);
            perintah.setString(6, nohp);
            perintah.setString(7, noktp);
            perintah.setString(8, email);
            perintah.setString(9, password);
            perintah.setString(10, lokasi);
            perintah.setString(11, deskripsiOrder);
            perintah.setString(12, statusOrder);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data order berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahOrder(int id, int idPaket, String tglOrder, String nmPelanggan, String alamat,
                          String nohp, String noktp, String email, String password,
                          String lokasi, String deskripsiOrder, String statusOrder) {
        try {
            String sql = "UPDATE `order` SET id_paket=?, tgl_order=?, nm_pelanggan=?, alamat=?, nohp=?, noktp=?, email=?, password=?, lokasi=?, deskripsi_order=?, status_order=? WHERE id_order=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, idPaket);
            perintah.setString(2, tglOrder);
            perintah.setString(3, nmPelanggan);
            perintah.setString(4, alamat);
            perintah.setString(5, nohp);
            perintah.setString(6, noktp);
            perintah.setString(7, email);
            perintah.setString(8, password);
            perintah.setString(9, lokasi);
            perintah.setString(10, deskripsiOrder);
            perintah.setString(11, statusOrder);
            perintah.setInt(12, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data order berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void deleteOrder(int id) {
        try {
            String sql = "DELETE FROM `order` WHERE id_order=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data order berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== 4. TABEL BANK ====================
    public void simpanBank(int id, String namaBank) {
        try {
            String sql = "INSERT INTO bank (id_bank, nm_bank) VALUES (?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, namaBank);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data bank berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahBank(int id, String namaBank) {
        try {
            String sql = "UPDATE bank SET nm_bank=? WHERE id_bank=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setString(1, namaBank);
            perintah.setInt(2, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data bank berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void deleteBank(int id) {
        try {
            String sql = "DELETE FROM bank WHERE id_bank=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data bank berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== 5. TABEL PEMBAYARAN ====================
    public void simpanPembayaran(int id, int idOrder, int idBank, String tglBayar, double jumlahBayar,
                                 String deskripsi, String buktiBayar, String statusBayar) {
        try {
            String sql = "INSERT INTO pembayaran (id_pembayaran, id_order, id_bank, tgl_pembayaran, jumlah_bayar, deskripsi_pembayaran, bukti_bayar, status_bayar) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setInt(2, idOrder);
            perintah.setInt(3, idBank);
            perintah.setString(4, tglBayar);
            perintah.setDouble(5, jumlahBayar);
            perintah.setString(6, deskripsi);
            perintah.setString(7, buktiBayar);
            perintah.setString(8, statusBayar);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pembayaran berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPembayaran(int id, int idOrder, int idBank, String tglBayar, double jumlahBayar,
                               String deskripsi, String buktiBayar, String statusBayar) {
        try {
            String sql = "UPDATE pembayaran SET id_order=?, id_bank=?, tgl_pembayaran=?, jumlah_bayar=?, deskripsi_pembayaran=?, bukti_bayar=?, status_bayar=? WHERE id_pembayaran=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, idOrder);
            perintah.setInt(2, idBank);
            perintah.setString(3, tglBayar);
            perintah.setDouble(4, jumlahBayar);
            perintah.setString(5, deskripsi);
            perintah.setString(6, buktiBayar);
            perintah.setString(7, statusBayar);
            perintah.setInt(8, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pembayaran berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void deletePembayaran(int id) {
        try {
            String sql = "DELETE FROM pembayaran WHERE id_pembayaran=?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pembayaran berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}