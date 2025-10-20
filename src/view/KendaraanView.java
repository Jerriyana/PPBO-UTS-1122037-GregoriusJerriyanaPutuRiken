package view;
import model.*;
import controller.*;

import java.util.ArrayList;
import java.util.Scanner;
public class KendaraanView {
    KendaraanController kendaraanController= new KendaraanController();
    Scanner scan = new Scanner(System.in);
    
    public KendaraanView(){
        menuUtama();
    }

    public void menuUtama(){
        System.out.println("Menu:\n1.Tambah Kendaraan\n2.Tampilkan Semua Kendaraan\n3. Urutkan Kendaraan Berdasarkan Kapasitas\n0. Keluar");
        System.out.print("Pilih : ");
        int pilih = scan.nextInt();
        switch (pilih) {
            case 1:                
                tambahKendaraan();
                return;
            case 2: 
                tampilSemauKendaraan();
                break;
            case 3: 
                sortByCapacity();
                break;
            case 0:
                System.exit(0);
            default:
                break;
        }
    }

    public void tambahKendaraan(){
        System.out.println("1. Mobil\n2. Truk\n3. Helikopter\n4. Pesawat\n0. Keluar");
        System.out.print("Pilih: ");
        int pilih = scan.nextInt();
        String nama = "";
        BahanBakar bahanBakar = null;
        int kapasitas = 0;
        int jumlahRoda = 0;
        int jumlahBalingBaling = 0;
        boolean isPesawatTempur = false;
        switch (pilih) {
            case 1:                
                System.out.print("Nama : ");
                nama = scan.next();
                System.out.print("Bahan bakar (BENSIN/DIESEL/AVTUR): ");
                bahanBakar = BahanBakar.valueOf(scan.next().toUpperCase());                
                System.out.print("Kapasitas Orang: ");
                kapasitas = scan.nextInt();                
                kendaraanController.tambahKendaraan(bahanBakar, kapasitas, nama);                
                break;                
            case 2:                
                System.out.print("Nama : ");
                nama = scan.next();       
                System.out.print("Jumlah Roda: ");
                jumlahRoda = scan.nextInt();
                kendaraanController.tambahKendaraan(nama, jumlahRoda);
                break;
            case 3:
                System.out.print("Nama : ");
                nama = scan.next();
                System.out.print("Kapasitas Orang: ");
                kapasitas = scan.nextInt(); 
                System.out.print("Jumlah Baling-Baling : ");
                jumlahBalingBaling = scan.nextInt();
                kendaraanController.tambahKendaraan(kapasitas, nama, jumlahBalingBaling);
                break;
            case 4: 
                System.out.print("Nama : ");
                nama = scan.next();
                System.out.print("Kapasitas Orang: ");
                kapasitas = scan.nextInt(); 
                System.out.print("Pesawat Tempur ? (True/False) : ");
                isPesawatTempur = scan.nextBoolean();
                System.out.print("Jumlah Roda: ");
                jumlahRoda = scan.nextInt();
                kendaraanController.tambahKendaraan(kapasitas, nama, isPesawatTempur, jumlahRoda);
                break;        
            case 0: 
                menuUtama();
                break;       
            default:
                break;
        }
        tambahKendaraan();
    }

    public void tampilSemauKendaraan(){
        ArrayList<String> listKendaraan = kendaraanController.getListKendaraan();
        for (String kendaraan : listKendaraan) {
            System.out.println(kendaraan);
        }
        menuUtama();
    }

    public void sortByCapacity(){
        // ArrayList<String> listKendaraan = kendaraanController.getListKendaraan();
        // for (String kendaraan : listKendaraan) {            
        //     System.out.println(kendaraan);
        // }
        // menuUtama();
    }
}
