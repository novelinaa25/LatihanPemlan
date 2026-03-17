package latihan;
public class AkunBank {
    private String nama;
    private String password;
    private String noRekening;
    private double saldo;

    // CONSTRUCTOR: Hanya memanggil setter
    public AkunBank(String nama, String password, String noRekening, double saldoAwal) {
        this.setNama(nama);
        this.setPassword(password);
        this.setNoRekening(noRekening);
        this.setSaldoAwal(saldoAwal);
    }   

    // --- SETTER DENGAN LOGIKA PERCABANGAN (DI LUAR CONSTRUCTOR) ---

    public void setNama(String nama) {
        if (nama.length() >= 4) {
            this.nama = nama;
        } else {
            System.out.println("Gagal: Nama '" + nama + "' kurang dari 4 huruf!");
        }
    }

    public void setNoRekening(String noRekening) {
        if (noRekening.length() >= 10) {
            this.noRekening = noRekening;
        } else {
            System.out.println("Gagal: Nomor Rekening '" + noRekening + "' kurang dari 10 karakter!");
        }
    }

    public void setPassword(String password) {
        if (password.length() >= 8 && password.contains("_")) {
            this.password = password;
        } else {
            System.out.println("Gagal: Password harus >= 8 karakter & mengandung underscore (_)");
        }
    }

    private void setSaldoAwal(double saldoAwal) {
        if (saldoAwal >= 0) {
            this.saldo = saldoAwal;
        } else {
            System.out.println("Gagal: Saldo awal tidak boleh negatif!");
            this.saldo = 0;
        }
    }

    // --- MEKANISME TRANSAKSI ---

    public void tarikTunai(double jumlah, String inputPass) {
        if (!inputPass.equals(this.password)) {
            System.out.println("Transaksi Ditolak: Password Salah!");
        } else if (jumlah > this.saldo) {
            System.out.println("Transaksi Ditolak: Saldo Tidak Cukup!");
        } else {
            this.saldo -= jumlah;
            System.out.println("Berhasil tarik tunai: " + jumlah);
        }
    }

    public void tampilkanInfo() {
        System.out.println("--- Detail Akun ---");
        System.out.println("Nama: " + this.nama);
        System.out.println("No Rek: " + this.noRekening);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("-------------------");
    }
}