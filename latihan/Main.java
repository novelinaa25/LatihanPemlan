package latihan;

public class Main {

    public static void main(String[] args) {
        // Data ditentukan langsung di sini (tidak interaktif)
        AkunBank nasabah1 = new AkunBank("Andi", "rahasia_123", "123456789011", 1000000);

        nasabah1.tampilkanInfo();

        // Tes ambil saldo dengan password benar
        nasabah1.tarikTunai(200000, "rahasia_123"); 

        // Tes ambil saldo dengan password salah
        nasabah1.tarikTunai(50000, "salah_pass");

        nasabah1.tampilkanInfo();
    }

}
