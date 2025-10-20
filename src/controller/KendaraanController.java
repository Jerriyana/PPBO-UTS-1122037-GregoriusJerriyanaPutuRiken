package controller;
import model.*;
import java.util.ArrayList;

public class KendaraanController {
    ArrayList <String> listKendaraan = new ArrayList<>();

    // Mobil 
    public void tambahKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama){
        Mobil mobil = new Mobil(bahanBakar, kapasitasOrang, nama, 4);
        listKendaraan.add(mobil.getDetails());        
    }

    // Truk 
    public void tambahKendaraan(String nama, int jumlahRoda){
        Truk truk = new Truk(BahanBakar.DIESEL, 3, nama, jumlahRoda);
        listKendaraan.add(truk.getDetails());
    }
    

    // // Helikopter 
    public void tambahKendaraan(int kapasitasOrang, String nama, int jumlahBalingBaling){        
        Helikopter helikopter = new Helikopter(BahanBakar.AVTUR, kapasitasOrang, nama, jumlahBalingBaling);
        listKendaraan.add(helikopter.getDetails());
    }

    // // Pesawat
    public void tambahKendaraan(int kapasitasOrang, String nama, boolean isPesawatTempur, int jumlahRoda){
        Pesawat pesawat = new Pesawat(BahanBakar.AVTUR, kapasitasOrang, nama, jumlahRoda, isPesawatTempur);
        listKendaraan.add(pesawat.getDetails());
    }

    public ArrayList<String> getListKendaraan(){
        return listKendaraan;
    }

}
