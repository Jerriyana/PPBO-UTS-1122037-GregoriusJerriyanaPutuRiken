package model;

public class Truk extends Kendaraan{
    private int jumlahRoda;

    public Truk(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

   
    @Override
    public String getDetails() {        
        return 
        "Truk: " + getNama() + ", " +
        "Kapasitas orang: " + getKapasitasOrang() + ", " +
        "Jumlah roda: " + getJumlahRoda() + ", " + 
        "Bahan Bakarnya: " + getBahanBakar()
        ;
    }    
}
