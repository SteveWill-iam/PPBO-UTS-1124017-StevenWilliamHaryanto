package models;

public class Pesawat extends Kendaraan implements Kargoable {

    private int jumlahRoda;
    private boolean isPesawatTempur;

    public Pesawat(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
        this.isPesawatTempur = isPesawatTempur;
    }

    public int getJumlahRoda() {
        return this.jumlahRoda;
    }

    public boolean getIsPesawatTempur() {
        return this.isPesawatTempur;
    }

    @Override
    public String getDetails() {
        return "Sebuah Pesawat";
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
