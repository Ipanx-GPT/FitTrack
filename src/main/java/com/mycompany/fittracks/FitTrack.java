
package com.mycompany.fittracks.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FitTrack {

    private DashboardFitTrack dashboard;
    private ArrayList<Latihan> daftarLatihan;
    private HashMap<String, Pengguna> dataPengguna;

    // Constructor
    public FitTrack() {
        dashboard = new DashboardFitTrack();
        daftarLatihan = new ArrayList<>();
        dataPengguna = new HashMap<>();
    }
    
    public void hapusLatihan(Latihan latihan) {
        
        if (latihan == null) {
            throw new IllegalArgumentException(
                    "Latihan tidak boleh kosong.");
        }
        
        if (!daftarLatihan.remove(latihan)) {
            throw new IllegalArgumentException(
                    "Latihan tidak ditemukan.");
        }
    }
    
    // ==============================
    // PENGELOLAAN LATIHAN
    // ==============================

    public void tambahLatihan(Latihan latihan) {

        if (latihan == null) {
            throw new IllegalArgumentException(
                    "Data latihan tidak boleh kosong.");
        }

        daftarLatihan.add(latihan);

        System.out.println("Latihan berhasil ditambahkan.");
    }

    public void tampilkanSemuaLatihan() {

        if (daftarLatihan.isEmpty()) {
            System.out.println("Belum ada latihan.");
            return;
        }

        System.out.println("\n===== DAFTAR LATIHAN =====");

        for (int i = 0; i < daftarLatihan.size(); i++) {
            System.out.println("\nData ke-" + (i + 1));
            daftarLatihan.get(i).tampilkanInfo();
        }
    }

    public Latihan cariLatihan(String nama)
            throws LatihanTidakDitemukanException {

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama latihan tidak boleh kosong.");
        }

        for (Latihan latihan : daftarLatihan) {

            if (latihan.getNama().equalsIgnoreCase(nama.trim())) {
                return latihan;
            }
        }

        throw new LatihanTidakDitemukanException(
                "Latihan " + nama + " tidak ditemukan.");
    }

    public void hapusLatihan(String nama)
            throws LatihanTidakDitemukanException {

        Latihan latihan = cariLatihan(nama);
        daftarLatihan.remove(latihan);

        System.out.println("Latihan berhasil dihapus.");
    }

    public Latihan getLatihan(int index) {

        if (index < 0 || index >= daftarLatihan.size()) {
            throw new IllegalArgumentException(
                    "Nomor latihan tidak valid.");
        }

        return daftarLatihan.get(index);
    }

    public int getJumlahLatihan() {
        return daftarLatihan.size();
    }

    // ==============================
    // PENGELOLAAN PENGGUNA
    // ==============================

    public void tambahPengguna(Pengguna pengguna) {

        if (pengguna == null) {
            throw new IllegalArgumentException(
                    "Data pengguna tidak boleh kosong.");
        }

        String id = pengguna.getId();

        if (dataPengguna.containsKey(id)) {
            throw new IllegalArgumentException(
                    "ID pengguna sudah terdaftar.");
        }

        dataPengguna.put(id, pengguna);

        System.out.println("Pengguna berhasil ditambahkan.");
    }

    public Pengguna cariPengguna(String id) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "ID pengguna tidak boleh kosong.");
        }

        Pengguna pengguna = dataPengguna.get(id.trim());

        if (pengguna == null) {
            throw new IllegalArgumentException(
                    "Pengguna tidak ditemukan.");
        }

        return pengguna;
    }

    public void tampilkanSemuaPengguna() {

        System.out.println("\n===== DAFTAR PENGGUNA =====");

        if (dataPengguna.isEmpty()) {
            System.out.println("Belum ada pengguna.");
            return;
        }

        for (Map.Entry<String, Pengguna> data
                : dataPengguna.entrySet()) {

            System.out.println("\nID: " + data.getKey());
            System.out.println(
                    "Nama: " + data.getValue().getNama());
        }

        System.out.println(
                "Total pengguna: " + dataPengguna.size());
    }

    public int getJumlahPengguna() {
        return dataPengguna.size();
    }

    // ==============================
    // DASHBOARD
    // ==============================

    public void tampilkanDashboard() {

        dashboard.tampilkanDashboard(
                daftarLatihan.size(),
                dataPengguna.size());
    }

    // ==============================
    // FILE I/O
    // ==============================

    public void simpanData(String namaFile) throws IOException {

        if (namaFile == null || namaFile.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama file tidak boleh kosong.");
        }

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(namaFile))) {

            output.writeObject(daftarLatihan);
            output.writeObject(dataPengguna);
        }
    }

    @SuppressWarnings("unchecked")
    public void muatData(String namaFile)
            throws IOException, ClassNotFoundException {

        if (namaFile == null || namaFile.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama file tidak boleh kosong.");
        }

        File fileData = new File(namaFile);

        if (!fileData.exists()) {
            throw new FileNotFoundException(
                    "File data tidak ditemukan: " + namaFile);
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(fileData))) {

            Object objekLatihan = input.readObject();
            Object objekPengguna = input.readObject();

            if (!(objekLatihan instanceof List<?>)
                    || !(objekPengguna instanceof Map<?, ?>)) {

                throw new IOException(
                        "Format file data FitTrack tidak sesuai.");
            }

            List<?> daftarSementara =
                    (List<?>) objekLatihan;

            Map<?, ?> penggunaSementara =
                    (Map<?, ?>) objekPengguna;

            ArrayList<Latihan> latihanBaru = new ArrayList<>();

            for (Object objek : daftarSementara) {

                if (!(objek instanceof Latihan)) {
                    throw new IOException(
                            "Terdapat data latihan yang tidak valid.");
                }

                latihanBaru.add((Latihan) objek);
            }

            HashMap<String, Pengguna> penggunaBaru =
                    new HashMap<>();

            for (Map.Entry<?, ?> entri
                    : penggunaSementara.entrySet()) {

                if (!(entri.getKey() instanceof String)
                        || !(entri.getValue() instanceof Pengguna)) {

                    throw new IOException(
                            "Terdapat data pengguna yang tidak valid.");
                }

                String id = (String) entri.getKey();
                Pengguna pengguna = (Pengguna) entri.getValue();

                if (!id.equals(pengguna.getId())) {
                    throw new IOException(
                            "ID pengguna tidak sesuai dengan kunci data.");
                }

                penggunaBaru.put(id, pengguna);
            }

            // Data lama diganti setelah seluruh data berhasil diperiksa
            daftarLatihan = latihanBaru;
            dataPengguna = penggunaBaru;
        }
    }

    // Kompatibilitas dengan metode penyimpanan lama
    public void simpanDataKeFile() {

        try {

            simpanData("data_fittrack.dat");

            System.out.println(
                    "\n[SUCCESS] Data FITTRACK berhasil disimpan.");

            System.out.println(
                    "Jumlah latihan : " + daftarLatihan.size());

            System.out.println(
                    "Jumlah pengguna: " + dataPengguna.size());

            System.out.println("File: data_fittrack.dat");

        } catch (IOException e) {

            System.out.println(
                    "[ERROR] Gagal menyimpan data: "
                    + e.getMessage());
        }
    }

    // Kompatibilitas dengan metode pemuatan lama
    public boolean muatDataDariFile() {

        File fileData = new File("data_fittrack.dat");

        if (!fileData.exists()) {
            System.out.println(
                    "[INFO] File data belum tersedia.");
            return false;
        }

        try {

            muatData("data_fittrack.dat");

            System.out.println(
                    "\n[SUCCESS] Data berhasil dimuat kembali!");

            System.out.println(
                    "Jumlah latihan : " + daftarLatihan.size());

            System.out.println(
                    "Jumlah pengguna: " + dataPengguna.size());

            return true;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(
                    "[ERROR] Gagal memuat data: "
                    + e.getMessage());

            return false;
        }
    }

    // ==============================
    // RIWAYAT TRANSAKSI
    // ==============================

    public void bacaLogTransaksi() {

        File fileLog = new File("log_aktivitas.txt");

        System.out.println("\n===== RIWAYAT AKTIVITAS =====");

        if (!fileLog.exists()) {
            System.out.println(
                    "Belum ada file riwayat aktivitas.");
            return;
        }

        try (Scanner pembaca = new Scanner(fileLog)) {

            while (pembaca.hasNextLine()) {
                System.out.println(pembaca.nextLine());
            }

        } catch (FileNotFoundException e) {

            System.out.println(
                    "Gagal membaca file: " + e.getMessage());
        }

        System.out.println(
                "===== AKHIR RIWAYAT AKTIVITAS =====");
    }

    // ==============================
    // GETTER KOLEKSI
    // ==============================

    public List<Latihan> getDaftarLatihan() {

        return Collections.unmodifiableList(daftarLatihan);
    }

    public List<Pengguna> getDaftarPengguna() {

        return Collections.unmodifiableList(
                new ArrayList<>(dataPengguna.values()));
    }

    // ==============================
    // PENCARIAN LATIHAN
    // ==============================

    public List<Latihan> cariLatihanMengandung(String kataKunci) {

        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Kata kunci pencarian tidak boleh kosong.");
        }

        String kunci = kataKunci.trim().toLowerCase();

        List<Latihan> hasil = new ArrayList<>();

        for (Latihan latihan : daftarLatihan) {

            if (latihan.getNama().toLowerCase().contains(kunci)) {
                hasil.add(latihan);
            }
        }

        return Collections.unmodifiableList(hasil);
    }
}
