package tugas8;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Book> daftarBuku = new ArrayList<>();

        // Tambahkan beberapa buku contoh
        daftarBuku.add(new Book("Pemrograman Java"));
        daftarBuku.add(new Book("Algoritma dan Struktur Data"));
        daftarBuku.add(new Book("Basis Data MySQL"));
        daftarBuku.add(new Book("Jaringan Komputer"));

        int pilihan;

        do {
            System.out.println("\n===== SISTEM PERPUSTAKAAN =====");
            System.out.println("1. Lihat semua Book");
            System.out.println("2. Cari Book berdasarkan judul");
            System.out.println("3. Pinjam Book");
            System.out.println("4. Kembalikan Book");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- Daftar Book ---");
                    for (Book b : daftarBuku) {
                        String status = b.dipinjam ? "Dipinjam" : "Tersedia";
                        System.out.println("- " + b.judul + " (" + status + ")");
                    }
                    break;

                case 2:
                    System.out.print("Masukkan judul Book yang dicari: ");
                    String cari = input.nextLine();
                    boolean ditemukan = false;

                    for (Book b : daftarBuku) {
                        if (b.judul.equalsIgnoreCase(cari)) {
                            ditemukan = true;
                            String status = b.dipinjam ? "Dipinjam" : "Tersedia";
                            System.out.println("Buku ditemukan: " + b.judul + " (" + status + ")");
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Buku tidak ditemukan!");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan judul Book yang ingin dipinjam: ");
                    String pinjam = input.nextLine();
                    boolean ada = false;

                    for (Book b : daftarBuku) {
                        if (b.judul.equalsIgnoreCase(pinjam)) {
                            ada = true;
                            if (!b.dipinjam) {
                                b.dipinjam = true;
                                System.out.println("Buku \"" + b.judul + "\" berhasil dipinjam.");
                            } else {
                                System.out.println("Maaf, buku \"" + b.judul + "\" sedang dipinjam.");
                            }
                            break;
                        }
                    }

                    if (!ada) {
                        System.out.println("Buku tidak ditemukan di daftar!");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan judul Book yang dikembalikan: ");
                    String kembali = input.nextLine();
                    boolean ditemukanKembali = false;

                    for (Book b : daftarBuku) {
                        if (b.judul.equalsIgnoreCase(kembali)) {
                            ditemukanKembali = true;
                            if (b.dipinjam) {
                                b.dipinjam = false;
                                System.out.println("Buku \"" + b.judul + "\" berhasil dikembalikan.");
                            } else {
                                System.out.println("Buku \"" + b.judul + "\" belum dipinjam.");
                            }
                            break;
                        }
                    }

                    if (!ditemukanKembali) {
                        System.out.println("Buku tidak ditemukan di daftar!");
                    }
                    break;

                case 0:
                    System.out.println("Keluar dari sistem...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);
    }
}