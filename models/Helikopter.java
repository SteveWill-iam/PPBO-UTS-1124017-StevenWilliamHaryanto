package models;

public class Helikopter extends Kendaraan {

    private int jumlahBalingBaling;

    public Helikopter(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahBalingBaling) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahBalingBaling = jumlahBalingBaling;
    }

    public int getJumlahBalingBaling() {
        return this.jumlahBalingBaling;
    }

    @Override
    public String getDetails() {
        return "Sebuah Helikopter";
    }
}
