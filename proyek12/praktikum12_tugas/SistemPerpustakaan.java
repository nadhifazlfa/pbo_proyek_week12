/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum12_tugas;

/**
 *
 * @author ASUS
 */
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemPerpustakaan {
    private static final String TEXT_FILE = "buku.txt";
    private static final String SERIAL_FILE = "buku.ser";
    private static List<Buku> daftarBuku = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n=== Menu Perpustakaan ===");
            System.out.println("1. Tambah Buku Baru");
            System.out.println("2. Simpan ke File Teks");
            System.out.println("3. Simpan ke File Serial");
            System.out.println("4. Tampilkan Buku dari File Teks");
            System.out.println("5. Tampilkan Buku dari File Serial");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilihan) {
                case 1 -> tambahBuku(scanner);
                case 2 -> simpanKeFileTeks();
                case 3 -> simpanKeFileSerial();
                case 4 -> bacaDariFileTeks();
                case 5 -> bacaDariFileSerial();
                case 6 -> {
                    System.out.println("Keluar program.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }
    
    private static void tambahBuku(Scanner scanner) {
        System.out.print("Judul: ");
        String judul = scanner.nextLine();
        System.out.print("Pengarang: ");
        String pengarang = scanner.nextLine();
        System.out.print("Tahun Terbit: ");
        int tahun = scanner.nextInt();
        scanner.nextLine();
        daftarBuku.add(new Buku(judul, pengarang, tahun));
        System.out.println("Buku berhasil ditambahkan.");
    }
    
    private static void simpanKeFileTeks() { 
        try (FileWriter writer = new FileWriter(TEXT_FILE)) {
            for (Buku b : daftarBuku) {
                writer.write(b.toString() + "\n");
            }
            System.out.println("Data buku berhasil disimpan ke " + TEXT_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke file teks.");
            e.printStackTrace();
        }
    }
    private static void simpanKeFileSerial() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SERIAL_FILE))) {
            oos.writeObject(daftarBuku);
            System.out.println("Data buku berhasil disimpan ke " + SERIAL_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke file serial.");
            e.printStackTrace();
        }
    }
    private static void bacaDariFileTeks() {
        System.out.println("\n--- Daftar Buku dari " + TEXT_FILE + " ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(TEXT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                System.out.println("Judul: " + data[0] + ", Pengarang: " + data[1] + ", Tahun: " + data[2]);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file teks.");
            e.printStackTrace();
        }
    }
        @SuppressWarnings("unchecked")
    private static void bacaDariFileSerial() {
        System.out.println("\n--- Daftar Buku dari " + SERIAL_FILE + " ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SERIAL_FILE))) {
            List<Buku> list = (List<Buku>) ois.readObject();
            for (Buku b : list) {
                b.tampilkanInfo();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal membaca file serial.");
            e.printStackTrace();
        }
    }   
}

