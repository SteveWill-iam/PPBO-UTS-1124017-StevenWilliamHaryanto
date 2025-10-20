package views;

import controllers.KendaraanController;
import java.util.List;
import models.BahanBakar;
import models.Kendaraan;
import utils.CLIUtil;

public class KendaraanView {

    KendaraanController kendaraanController;

    public KendaraanView() {
        this.kendaraanController = new KendaraanController();
    }

    public void render() {
        this.printMenu();
        int menu = CLIUtils.getInt();
        while (menu != 0) {
            switch (menu) {
                case 1:
                    this.handleTambahKendaraan();
                    break;
                case 2:
                    this.handlePrintKendaraan();
                    break;
                case 3:
                    this.handleSortKendaraan();
                    break;
                case 0:
                    return;
            }
            this.printMenu();
            menu = CLIUtils.getInt();
        }
    }

    private void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Tambah kendaraan");
        System.out.println("2. Tampilkan semua kendaraan");
        System.out.println("3. Urutkan kendaraan berdasarkan kapasitas");
        System.out.println("0. Keluar");
    }

    private int getMenuKendaraan() {
        System.out.println("Menu:");
        System.out.println("1. Mobil");
        System.out.println("2. Truk");
        System.out.println("3. Helikopter");
        System.out.println("4. Pesawat");
        System.out.print("Pilihanmu: ");
        return CLIUtils.getInt();
    }

    private BahanBakar getMenuBahanBakar() {
        System.out.println("1. Bensin");
        System.out.println("2. Diesel");
        System.out.println("3. Avtur");
        int pilihan = CLIUtils.getInt();
        switch (pilihan) {
            case 1:
                return BahanBakar.BENSIN;
            case 2:
                return BahanBakar.DIESEL;
            case 3:
                return BahanBakar.AVTUR;
        }
        return BahanBakar.BENSIN;
    }

    private void handleTambahKendaraan() {
        int tipe = getMenuKendaraan();
        String nama = CLIUtils.askForString("Masukkan nama kendaraan: ");
        switch (tipe) {
            //mobil
            case 1:
                System.out.println("Masukan Bahan Bakar: ");
                BahanBakar bahanBakar = getMenuBahanBakar();
                System.out.println("Masukan Kapasitas Orang: ");
                int kapasitasOrang = CLIUtils.getInt();
                int jumlahRoda = 4; //selalu
                boolean isTruk = false;
                kendaraanController.addKendaraan(bahanBakar, kapasitasOrang, nama, jumlahRoda, isTruk);
                break;
            //truk
            case 2:
                BahanBakar bahanBakar = BahanBakar.DIESEL; //selalu
                int kapasitasOrang = 3; //selalu
                System.out.println("Masukan Jumlah Roda: ");
                int jumlahRoda = CLIUtils.getInt();
                boolean isTruk = true;
                kendaraanController.addKendaraan(bahanBakar, kapasitasOrang, nama, jumlahRoda, isTruk);
                break;
            //helikopter
            case 3:
                BahanBakar bahanBakar = BahanBakar.AVTUR; //selalu
                System.out.println("Masukan Kapasitas Orang: ");
                int kapasitasOrang = CLIUtils.getInt();
                System.out.println("Masukan Baling-Baling: ");
                int jumlahBalingBaling = CLIUtils.getInt();
                kendaraanController.addKendaraan(bahanBakar, kapasitasOrang, nama, jumlahBalingBaling);
                break;
            //pesawat
            case 4:
                BahanBakar bahanBakar = BahanBakar.AVTUR; //selalu
                System.out.println("Masukan Kapasitas Orang: ");
                int kapasitasOrang = CLIUtils.getInt();
                System.out.println("Masukan Jumlah Roda: ");
                int jumlahRoda = CLIUtils.getInt();
                System.out.println("Apakah pesawat tempur? true / false");
                boolean isPesawatTempur = CLIUtils.getBoolean();
                kendaraanController.addKendaraan(bahanBakar, kapasitasOrang, nama, jumlahRoda, isPesawatTempur);
                break;
        }
    }

    private void handlePrintKendaraan() {
        
    }

    private void handleSortKendaraan() {

    }
}
