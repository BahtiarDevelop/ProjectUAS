import java.util.Scanner;

    public class Project_UAS {
        static Scanner sc = new Scanner(System.in);

        static String namaPeminjam = "";
        static String alamatPeminjam = "";
        static String noTelpPeminjam = "";
        static String[] kodeAlat = {"A01", "A02", "A03", "A04", "A05", "A06"};
        static String[] namaAlat = {"Tenda Dome", "Carrier 60L", "Sleeping Bag", "Matras", "Kompor Portable", "Headlamp"};

        static int[] hargaSewa = {50000, 25000, 15000, 5000, 10000, 5000};     // per hari
        static int[] hargaGanti = {600000, 450000, 250000, 80000, 200000, 120000};
        static int[] jumlahSewa = new int[kodeAlat.length];    // awalnya 0 semua
        static int[] jumlahRusak = new int[kodeAlat.length];   // awalnya 0 semua

        static int tglPinjam = 0;
        static int tglKembali = 0;
        static int lamaSewa = 0;

        static void tampilkanMenu() {
            System.out.println("\n=== PEMINJAMAN ALAT MENDAKI ===");
            System.out.println("1. Isi data peminjam");
            System.out.println("2. Lihat daftar alat");
            System.out.println("3. Sewa alat");
            System.out.println("4. Input tanggal pinjam & kembali");
            System.out.println("5. Pengembalian");
            System.out.println("6. Pembayaran & kembalian");
            System.out.println("0. Keluar");
        
        }

        static int bacaMenu() {
            System.out.print("Pilih menu: ");
            if (!sc.hasNextInt()) {
                sc.nextLine(); // Clear invalid input
                return -1; // Return an invalid menu option
            }int menu = sc.nextInt();
            sc.nextLine(); // Clear the newline character from the buffer
            return menu;
        }

        public static void main(String[] args) {
            int menu;
            do {
                tampilkanMenu();
                menu = bacaMenu();
                switch (menu) {
                    case 1:
                        inputDataPeminjam();
                        break;
                    case 2:
                        tampilkanDaftarAlat();
                        break;
                    case 3:
                        sewaAlat();
                        break;
                    case 4:
                        inputTanggal();
                        break;
                    case 5:
                        System.out.println("Proses pengembalian alat:");
                        break;
                    case 6:
                        System.out.println("Proses pembayaran & kembalian:");
                        break;
                    case 0:
                        System.out.println("Terima kasih telah menggunakan layanan kami.");
                        break;
                    default:
                        System.out.println("Menu tidak valid. Silakan pilih menu yang tersedia.");
                }
            } while (menu != 0);
        }

        static void inputDataPeminjam() {
            System.out.println("\n=== DATA PEMINJAM====");

            do {
                System.out.print("Masukkan nama peminjam: ");
                namaPeminjam = sc.nextLine();
                if (namaPeminjam.isEmpty()) {
                    System.out.println("Nama peminjam tidak boleh kosong. Silakan masukkan kembali.");
                }
            } while (namaPeminjam.isEmpty());
            
            do {
                System.out.print("Masukkan alamat peminjam: ");
                alamatPeminjam = sc.nextLine();
                if (alamatPeminjam.isEmpty()) {
                    System.out.println("Alamat peminjam tidak boleh kosong. Silakan masukkan kembali.");
                }       
            } while (alamatPeminjam.isEmpty());

            do  {
                System.out.print("Masukkan nomor telepon peminjam: ");
                noTelpPeminjam = sc.nextLine();
                if (noTelpPeminjam.isEmpty()) {
                    System.out.println("Nomor telepon peminjam tidak boleh kosong. Silakan masukkan kembali.");
                }
            } while (noTelpPeminjam.isEmpty());
            System.out.println("halo, " + namaPeminjam + " alamat anda di " + alamatPeminjam + " dan nomor telepon anda adalah " + noTelpPeminjam);
            }

        static void tampilkanDaftarAlat() {
            System.out.println("Daftar alat yang tersedia:");
            for (int i = 0; i < kodeAlat.length; i++) {
                System.out.println(kodeAlat[i] + " - " + namaAlat[i]);
            }
        }

        static int bacaAngka(String pesan, int min, int max) {
            while (true) {
                System.out.print(pesan);
                if (!sc.hasNextInt()) {
                    sc.nextLine();
                    System.out.println("Input harus berupa angka!");
                    continue;
                }
                int angka = sc.nextInt();
                sc.nextLine();
                if (angka < 0 || angka > 9999999999) {
                    System.out.println("Angka harus antara " + min + " dan " + max);
                } else {
                    return angka;
                }
            }
        }
        static void sewaAlat() {
            tampilkanDaftarAlat();
            System.out.println("Ketik kode alat yang disewa. Ketik 0 jika selesai.");

            String input;
            do {
                System.out.print("Kode alat: ");
                input = sc.nextLine().trim();

                if (!input.equals("0")) {
                    boolean ketemu = false;

                    for (int i = 0; i < kodeAlat.length; i++) {
                        if (kodeAlat[i].equalsIgnoreCase(input)) {
                            int jumlah = bacaAngka("Jumlah " + namaAlat[i] + " yang disewa: ", 1, 99);
                            jumlahSewa[i] += jumlah;
                            System.out.println(namaAlat[i] + " ditambahkan. Total disewa: " + jumlahSewa[i]);
                            ketemu = true;
                        }
                    }

                    if (!ketemu) {
                        System.out.println("Kode " + input + " tidak ditemukan.");
                    }
                }
            } while (!input.equals("0"));
        }

        static void inputTanggal() {
            tglPinjam = bacaAngka("Tanggal pinjam (1-31): ", 1, 31);
            do {
                tglKembali = bacaAngka("Tanggal kembali (1-31): ", 1, 31);
                if (tglKembali <= tglPinjam) {
                    System.out.println("Tanggal kembali harus setelah tanggal pinjam!");
                }
            } while (tglKembali <= tglPinjam);
            lamaSewa = tglKembali - tglPinjam;
            System.out.println("Lama sewa: " + lamaSewa + " hari");
        }

        static void pengembalian() {
            boolean adaSewa = false;
            for (int i = 0; i < kodeAlat.length; i++) {
                if (jumlahSewa[i] > 0) {
                    adaSewa = true;
                    jumlahRusak[i] = bacaAngka(namaAlat[i] + " disewa " + jumlahSewa[i]
                            + ", berapa yang rusak? ", 0, jumlahSewa[i]);
                }
            }
            if (!adaSewa) {
                System.out.println("Belum ada alat yang disewa. Pilih menu 3 dulu.");
            }
        }

        static int hitungBiaya(int harga, int jumlah, int pengali) {
            return harga * jumlah * pengali;
        }

        static int hitungKembalian(int uang, int total) {
            return uang - total;
        }

        static void pembayaran() {
            if (lamaSewa == 0) {
                System.out.println("Isi tanggal dulu di menu 4.");
                return;
            }

            int totalSewa = 0;
            int totalGanti = 0;

            System.out.println("\n=== RINCIAN ===");
            System.out.println("Peminjam : " + namaPeminjam);
            System.out.println("No HP    : " + noHp);
            System.out.println("Lama sewa: " + lamaSewa + " hari");
            for (int i = 0; i < kodeAlat.length; i++) {
                if (jumlahSewa[i] > 0) {
                    int sewa = hitungBiaya(hargaSewa[i], jumlahSewa[i], lamaSewa);
                    int ganti = hitungBiaya(hargaGanti[i], jumlahRusak[i], 1);
                    totalSewa += sewa;
                    totalGanti += ganti;
                    System.out.println(namaAlat[i] + " x" + jumlahSewa[i] + " = Rp" + sewa);
                    if (jumlahRusak[i] > 0) {
                        System.out.println("  Rusak " + jumlahRusak[i] + " -> ganti rugi Rp" + ganti);
                    }
                }
            }

            if (totalSewa == 0) {
                System.out.println("Belum ada alat yang disewa.");
                return;
            }

            int total = totalSewa + totalGanti;
            System.out.println("Total sewa      : Rp" + totalSewa);
            System.out.println("Total ganti rugi: Rp" + totalGanti);
            System.out.println("TOTAL BAYAR     : Rp" + total);

            int uang;
            do {
                uang = bacaAngka("Uang dibayar: Rp", 0, 1000000000);
                if (uang < total) {
                    System.out.println("Uang kurang Rp" + (total - uang) + "!");
                }
            } while (uang < total);

            System.out.println("Kembalian: Rp" + hitungKembalian(uang, total));
        }
    }