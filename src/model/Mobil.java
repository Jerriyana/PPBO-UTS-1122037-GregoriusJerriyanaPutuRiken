package model;

public class Mobil extends Kendaraan{
    private int jumlahRoda;

    public Mobil(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda) {
        super(bahanBakar, kapasitasOrang, nama);        
        this.jumlahRoda = jumlahRoda;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    @Override
    public String getDetails() {        
         return 
        "Mobil: " + getNama() + ", " +
        "Kapasitas orang: " + getKapasitasOrang() + ", " +
        "Jumlah roda: " + getJumlahRoda() + ", " + 
        "Bahan Bakarnya: " + getBahanBakar()
        ;
    }
        
}
