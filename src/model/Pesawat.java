package model;

public class Pesawat extends Kendaraan{
    private int jumlahRoda;
    private boolean isPesawatTempur;
    
    public Pesawat(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
        this.isPesawatTempur = isPesawatTempur;
    }
    public int getJumlahRoda() {
        return jumlahRoda;
    }
    public boolean isPesawatTempur() {
        return isPesawatTempur;
    }
    @Override
    public String getDetails() {        
         return 
        "Pesawat: " + getNama() + ", " +
        "Kapasitas orang: " + getKapasitasOrang() + ", " +
        "jenis pesawat: " + (isPesawatTempur() ? "pesawat tempur" : "pesawat biasa") + ", " + 
        "Bahan Bakarnya: " + getBahanBakar() + 
        "Jumlah Roda: " + getJumlahRoda()
        ;
    }

    
}
