import java.util.Scanner;

    public class Project_UAS {
        static Scanner sc = new Scanner(System.in);

        static String namaPeminjam = "";
        static String alamatPeminjam = "";
        static String noTelpPeminjam = "";
        static String[] kodeAlat = {"A01", "A02", "A03", "A04", "A05", "A06"};
        static String[] namaAlat = {"Tenda Dome", "Carrier 60L", "Sleeping Bag", "Matras", "Kompor Portable", "Headlamp"};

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
                        System.out.println("Masukkan data alat yang akan disewa:");
                        break;
                    case 4:
                        System.out.println("Masukkan tanggal pinjam & kembali:");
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
            Systemout.println('\n=== DATA PEMINJAM====');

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

        
    }