package Main;

import Model.modelFestival;
import Service.serviceFestival;
import Database.tampilkanData;

import java.util.Scanner;

public class mainFestival {

    private static String inputWajib(Scanner input, String pesan) {
        String data;
        do {
            System.out.print(pesan);
            data = input.nextLine().trim();
            if (data.isEmpty()) {
                System.out.println("Input tidak boleh kosong!");
            }
        } while (data.isEmpty());
        return data;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        serviceFestival service = new serviceFestival();

        int pilihan = 0; 
        while (true) {
            System.out.println("\n=== MANAJEMEN DAFTAR FESTIVAL BUDAYA ===");
            System.out.println("1. Tambah Festival");
            System.out.println("2. Tampilkan Semua Festival");
            System.out.println("3. Update Festival");
            System.out.println("4. Hapus Festival");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            if (!input.hasNextInt()) {
                System.out.println("Pilihan harus berupa angka!");
                input.nextLine();
                continue;
            }

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- Tambah Festival ---");
                    String nama = inputWajib(input, "Nama Festival: ");
                    String asal = inputWajib(input, "Asal: ");
                    String tanggal = inputWajib(input, "Tanggal Pelaksanaan: ");
                    String jenis = inputWajib(input, "Jenis Festival: ");

                    modelFestival fBaru = new modelFestival(nama, asal, tanggal, jenis);
                    service.tambahFestival(fBaru);
                    break;

                case 2:
                    System.out.println("\n--- Daftar Festival ---");
                    tampilkanData.tampilkanSemua();
                    break;

                case 3:
                    System.out.println("\n--- Update Festival ---");
                    System.out.print("Masukkan ID Festival: ");
                    if (!input.hasNextInt()) {
                        System.out.println("ID harus berupa angka!");
                        input.nextLine();
                        break;
                    }
                    int idUbah = input.nextInt(); input.nextLine();

                    String namaUbah = inputWajib(input, "Nama Festival Baru: ");
                    String asalUbah = inputWajib(input, "Asal Baru: ");
                    String tanggalUbah = inputWajib(input, "Tanggal Baru: ");
                    String jenisUbah = inputWajib(input, "Jenis Festival Baru: ");

                    modelFestival fUpdate = new modelFestival(idUbah, namaUbah, asalUbah, tanggalUbah, jenisUbah);
                    service.updateFestival(fUpdate);
                    break;

                case 4:
                    System.out.println("\n--- Hapus Festival ---");
                    System.out.print("Masukkan ID Festival: ");
                    if (!input.hasNextInt()) {
                        System.out.println("ID harus berupa angka!");
                        input.nextLine();
                        break;
                    }
                    int idHapus = input.nextInt();
                    input.nextLine();
                    service.hapusFestival(idHapus);
                    break;

                case 5:
                    System.out.println("Keluar dari program. Terimakasih ^-^");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
