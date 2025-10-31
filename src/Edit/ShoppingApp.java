package Edit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ShoppingApp implements SistemBelanja {
    private String[] items = {"Apel", "Pisang", "Jeruk", "Susu", "Roti"};
    private double[] price = {2500, 1500, 3000, 4000, 2000};
    private int[] stock = {5, 10, 8, 6, 7};
    private double saldoUser = 20000;
    private final int MAX_ITEM = 10;

    public ShoppingApp() {
        this.items = items;
        this.price = price;
        this.stock = stock;
        this.saldoUser = saldoUser;
    }

    @Override
    public void tampilkanBarang() {
        System.out.println("\n=== Selamat Datang di Toko Sederhana ===");
        System.out.println("Saldo Anda saat ini: Rp" + getSaldoUser());
        for (int i = 0; i < getItems().length; i++) {
            System.out.println((i + 1) + ". " + getItems()[i] + " - Rp" + getPrice()[i] + " | Stok: " + getStock()[i]);
        }
    }

    @Override
    public void Transaksi() {
        Scanner scanner = new Scanner(System.in);
        double totalBelanja = 0;
        int totalItemDibeli = 0;

        while (true) {
            try {
                if (getSaldoUser() <= 0) {
                    System.out.println("\nSaldo Anda habis! Tidak dapat melanjutkan pembelian.");
                    break;
                }

                System.out.print("\nBerapa banyak item yang ingin dibeli? (Maks " + getMAX_ITEM() + "): ");
                int jumlah = scanner.nextInt();

                if (jumlah <= 0 || jumlah > getMAX_ITEM()) {
                    System.out.println("Jumlah tidak valid! Maksimal pembelian " + getMAX_ITEM() + " item.");
                    continue;
                }

                for (int i = 0; i < jumlah; i++) {
                    System.out.print("Masukkan nomor barang ke-" + (i + 1) + ": ");
                    int pilihan = scanner.nextInt();

                    if (pilihan <= 0 || pilihan > getItems().length) {
                        System.out.println("Pilihan tidak valid, silakan ulangi.");
                        i--;
                        continue;
                    }

                    if (getStock()[pilihan - 1] == 0) {
                        System.out.println("Stok " + getItems()[pilihan - 1] + " sudah habis!");
                        i--;
                        continue;
                    }

                    double harga = getPrice()[pilihan - 1];

                    if (getSaldoUser() < harga) {
                        System.out.println("Saldo tidak cukup untuk membeli " + getItems()[pilihan - 1] + "!");
                        cetakNota(totalBelanja, totalItemDibeli);
                        return;
                    }

                    saldoNew(harga);
                    getStock()[pilihan - 1]--;
                    totalBelanja += harga;
                    totalItemDibeli++;

                    System.out.println(getItems()[pilihan - 1] + " berhasil dibeli seharga Rp" + harga);
                    System.out.println("Sisa saldo: Rp" + getSaldoUser());

                    if (getSaldoUser() <= 0) {
                        System.out.println("\nSaldo Anda habis!");
                        cetakNota(totalBelanja, totalItemDibeli);
                        return;
                    }
                }

                cetakNota(totalBelanja, totalItemDibeli);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka. Silakan ulangi.");
                scanner.nextLine();
            }
        }
    }

    private void saldoNew(double harga) {
        setSaldoUser(getSaldoUser() - harga);
    }

    @Override
    public void cetakNota(double total, int jumlah) {
        System.out.println("\n=== NOTA BELANJA ===");
        System.out.println("Total item dibeli: " + jumlah);
        System.out.println("Total belanja: Rp" + total);
        System.out.println("Sisa saldo: Rp" + getSaldoUser());
        System.out.println("Terima kasih telah berbelanja di Toko Sederhana!");
        System.out.println("Jangan Lupa Mampir Kembali Ya...");
        System.out.println("Sukses selalu");
    }

    public String[] getItems() {
        return items;
    }

    public void setItems(String[] items) {
        this.items = items;
    }

    public double[] getPrice() {
        return price;
    }

    public void setPrice(double[] price) {
        this.price = price;
    }

    public int[] getStock() {
        return stock;
    }

    public void setStock(int[] stock) {
        this.stock = stock;
    }

    public double getSaldoUser() {
        return saldoUser;
    }

    public void setSaldoUser(double saldoUser) {
        this.saldoUser = saldoUser;
    }

    public int getMAX_ITEM() {
        return MAX_ITEM;
    }


}
