package models;

public class Truk extends Kendaraan implements Kargoable {

    private int jumlahRoda;

    public Truk(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
    }

    public int getJumlahRoda() {
        return this.jumlahRoda;
    }

    @Override
    public String getDetails() {
        return "Sebuah Truk";
    }

    @Override
    public void loadKargo() {
        System.out.println("Masukin Kargo");
    }

    @Override
    public void unloadKargo() {
        System.out.println("Keluarin kargo");
    }
}
