import java.util.Scanner;

public class Main {
    //scanner untuk menerima input
    static Scanner input= new Scanner(System.in);

    //array untuk menyimpan objek mahasiswa
    static Mahasiswa[] daftar = new Mahasiswa[5];

    //method untuk menampilkan informasi seluruh mahasiswa
    static void tampilkanInfo() {
        System.out.println("\n=== Data Mahasiswa ===");

        //loop untuk menampilkan semua data mahasiswa
        for (int i = 0; i < 5; i++) {
            daftar[i].tampilkanData();
        }
    }

    //method untuk mengupdate IPK mahasiswa
    static void perbaruiIpk() {
        System.out.println("\nMasukkan NIM mahasiswa yang ingin diupdate: ");
        String nim = input.nextLine();
        Mahasiswa mhs = null;

        //loop untuk mencari mahasiswa berdasarkan NIM
        for (int i = 0; i < 5; i++) {
            if (daftar[i].getNim().equals(nim)) {
                mhs = daftar[i];
                break;
            }
        }

        //mengakhiri method jika NIM yang dicari tidak ditemukan
        if (mhs == null) {
            System.out.println("Mahasiswa dengan NIM tersebut tidak ditemukan.");
            return;
        }

        System.out.println("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();
        mhs.updateIpk(ipkBaru);
    }

    public static void main(String[] args) {
        //membuat objek mahasiswa
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akutansi", 3.20);

        int pilihan = 0;
        while (pilihan != 3) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Tampilkan Info");
            System.out.println("2. Update IPK Mahasiswa");
            System.out.println("3. Keluar");

            pilihan = input.nextInt();
            input.nextLine(); //membuang newline
            switch (pilihan) {
                case 1:
                    tampilkanInfo();
                    break;
                case 2:
                    perbaruiIpk();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}