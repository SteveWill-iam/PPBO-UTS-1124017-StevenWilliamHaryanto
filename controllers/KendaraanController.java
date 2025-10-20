package controllers;

import java.util.ArrayList;
import java.util.List;
import models.BahanBakar;
import models.Kendaraan;
import models.Helikopter;
import models.Mobil;
import models.Pesawat;
import models.Truk;

public class KendaraanController {

    List<Kendaraan> kendaraan;

    public KendaraanController() {
        this.kendaraan = new ArrayList<>();
    }

    //Mobil
    public void addKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda, boolean isTruk) {
        //Truk
        if (isTruk) {
            this.kendaraan.add(new Truk(bahanBakar, kapasitasOrang, nama, jumlahRoda));
        } else {
            this.kendaraan.add(new Mobil(bahanBakar, kapasitasOrang, nama, jumlahRoda));
        }
    }

    //Helikopter
    public void addKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahBalingBaling) {
        this.kendaraan.add(new Helikopter(bahanBakar, kapasitasOrang, nama, jumlahBalingBaling));
    }

    //Pesawat
    public void addKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        this.kendaraan.add(new Pesawat(bahanBakar, kapasitasOrang, nama, jumlahRoda, isPesawatTempur));
    }

    public List<Kendaraan> getAll() {
        return this.kendaraan;
    }
}
