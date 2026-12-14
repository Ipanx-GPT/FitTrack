
package com.mycompany.fittracks.test;

import com.mycompany.fittracks.model.FitTrack;
import com.mycompany.fittracks.model.Latihan;
import com.mycompany.fittracks.model.Pengguna;
import com.mycompany.fittracks.model.LatihanTidakDitemukanException;

import java.io.File;
import java.io.IOException;

public class ModelTest {

    // Class bantuan untuk menguji Latihan yang bersifat abstract
    static class LatihanContoh extends Latihan {

        public LatihanContoh(String nama, int durasi, String intensitas) {
            super(nama, durasi, intensitas);
        }

        @Override
        public void aksiKhusus() {
            System.out.println("Latihan contoh dijalankan.");
        }
    }

    public static void main(String[] args) {

        // Memastikan Java Assertion aktif
        if (!ModelTest.class.desiredAssertionStatus()) {
            throw new IllegalStateException(
                    "Assertion belum aktif. Jalankan program dengan -ea.");
        }

        System.out.println("===== PENGUJIAN MODEL FITTRACK =====");

        testKonstruktorLatihan();
        testKonstruktorPengguna();
        testTambahLatihan();
        testCariLatihan();
        testHapusLatihan();
        testTambahCariPengguna();
        testEncapsulation();
        testFileIO();

        System.out.println("\n==================================");
        System.out.println("SEMUA 8 PENGUJIAN BERHASIL!");
        System.out.println("==================================");
    }

    // TEST 1: Menguji konstruktor Latihan
    public static void testKonstruktorLatihan() {

        Latihan latihan = new LatihanContoh(
                " Bench Press ", 30, " Tinggi ");

        assert latihan.getNama().equals("Bench Press");
        assert latihan.getDurasiMenit() == 30;
        assert latihan.getIntensitas().equals("Tinggi");

        try {
            new LatihanContoh("", 30, "Tinggi");
            assert false : "Nama kosong seharusnya ditolak.";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        System.out.println("[PASS] Test 1 - Konstruktor Latihan");
    }

    // TEST 2: Menguji konstruktor Pengguna
    public static void testKonstruktorPengguna() {

        Pengguna pengguna = new Pengguna(
                " FT001 ", " Irfan Ahmad ", "irfan@email.com");

        assert pengguna.getId().equals("FT001");
        assert pengguna.getNama().equals("Irfan Ahmad");
        assert pengguna.getEmail().equals("irfan@email.com");

        try {
            new Pengguna("", "Irfan");
            assert false : "ID kosong seharusnya ditolak.";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        System.out.println("[PASS] Test 2 - Konstruktor Pengguna");
    }

    // TEST 3: Menguji penambahan latihan
    public static void testTambahLatihan() {

        FitTrack fitTrack = new FitTrack();

        Latihan latihan = new LatihanContoh(
                "Push Up", 20, "Sedang");

        fitTrack.tambahLatihan(latihan);

        assert fitTrack.getJumlahLatihan() == 1;
        assert fitTrack.getLatihan(0) == latihan;

        try {
            fitTrack.tambahLatihan(null);
            assert false : "Latihan null seharusnya ditolak.";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        System.out.println("[PASS] Test 3 - Tambah Latihan");
    }

    // TEST 4: Menguji pencarian latihan
    public static void testCariLatihan() {

        FitTrack fitTrack = new FitTrack();

        Latihan latihan = new LatihanContoh(
                "Lari Pagi", 25, "Sedang");

        fitTrack.tambahLatihan(latihan);

        try {
            Latihan hasil = fitTrack.cariLatihan("lari pagi");

            assert hasil == latihan;
            assert hasil.getNama().equals("Lari Pagi");

        } catch (LatihanTidakDitemukanException e) {
            assert false : "Latihan seharusnya ditemukan.";
        }

        System.out.println("[PASS] Test 4 - Cari Latihan");
    }

    // TEST 5: Menguji penghapusan latihan
    public static void testHapusLatihan() {

        FitTrack fitTrack = new FitTrack();

        Latihan latihan = new LatihanContoh(
                "Squat", 20, "Sedang");

        fitTrack.tambahLatihan(latihan);

        assert fitTrack.getJumlahLatihan() == 1;

        try {
            fitTrack.hapusLatihan("Squat");
        } catch (LatihanTidakDitemukanException e) {
            assert false : "Latihan seharusnya bisa dihapus.";
        }

        assert fitTrack.getJumlahLatihan() == 0;

        System.out.println("[PASS] Test 5 - Hapus Latihan");
    }

    // TEST 6: Menguji penambahan dan pencarian pengguna
    public static void testTambahCariPengguna() {

        FitTrack fitTrack = new FitTrack();

        Pengguna pengguna = new Pengguna(
                "FT001", "Irfan Ahmad");

        fitTrack.tambahPengguna(pengguna);

        assert fitTrack.getJumlahPengguna() == 1;

        Pengguna hasil = fitTrack.cariPengguna("FT001");

        assert hasil == pengguna;
        assert hasil.getNama().equals("Irfan Ahmad");

        // Menguji ID pengguna duplikat
        try {
            fitTrack.tambahPengguna(
                    new Pengguna("FT001", "Pengguna Baru"));

            assert false : "ID duplikat seharusnya ditolak.";

        } catch (IllegalArgumentException e) {
            assert true;
        }

        System.out.println("[PASS] Test 6 - Tambah dan Cari Pengguna");
    }

    // TEST 7: Menguji Encapsulation
    public static void testEncapsulation() {

        FitTrack fitTrack = new FitTrack();

        fitTrack.tambahLatihan(
                new LatihanContoh("Push Up", 15, "Sedang")
        );

        boolean latihanTerlindungi = false;

        try {
            fitTrack.getDaftarLatihan().add(
                    new LatihanContoh("Sit Up", 10, "Rendah")
            );
        } catch (UnsupportedOperationException e) {
            latihanTerlindungi = true;
        }

        assert latihanTerlindungi :
                "Daftar latihan masih bisa dimodifikasi!";

        fitTrack.tambahPengguna(
                new Pengguna("FT100", "Pengguna Test")
        );

        boolean penggunaTerlindungi = false;

        try {
            fitTrack.getDaftarPengguna().add(
                    new Pengguna("FT101", "Pengguna Baru")
            );
        } catch (UnsupportedOperationException e) {
            penggunaTerlindungi = true;
        }

        assert penggunaTerlindungi :
                "Daftar pengguna masih bisa dimodifikasi!";

        System.out.println("[PASS] Test 7 - Encapsulation Testing");
    }

    // TEST 8: Menguji Integration Testing File I/O
    public static void testFileIO() {

        String namaFile = "test_fittrack.dat";

        try {
            // Membuat objek FitTrack pertama
            FitTrack fitTrackAwal = new FitTrack();

            fitTrackAwal.tambahLatihan(
                    new LatihanContoh("Bench Press", 30, "Tinggi")
            );

            fitTrackAwal.tambahLatihan(
                    new LatihanContoh("Lari Pagi", 25, "Sedang")
            );

            fitTrackAwal.tambahPengguna(
                    new Pengguna("FT001", "Irfan Ahmad")
            );

            // Menyimpan data
            fitTrackAwal.simpanData(namaFile);

            File file = new File(namaFile);

            assert file.exists() :
                    "File penyimpanan tidak berhasil dibuat.";

            // Membuat objek FitTrack baru
            FitTrack fitTrackBaru = new FitTrack();

            // Memuat data
            fitTrackBaru.muatData(namaFile);

            // Memeriksa jumlah data
            assert fitTrackBaru.getJumlahLatihan() == 2 :
                    "Jumlah latihan tidak sesuai.";

            assert fitTrackBaru.getJumlahPengguna() == 1 :
                    "Jumlah pengguna tidak sesuai.";

            // Memeriksa isi data
            assert fitTrackBaru.cariLatihan("Bench Press")
                    .getNama().equals("Bench Press");

            assert fitTrackBaru.cariPengguna("FT001")
                    .getNama().equals("Irfan Ahmad");

            System.out.println(
                    "[PASS] Test 8 - Integration Testing File I/O"
            );

        } catch (IOException | ClassNotFoundException
                | LatihanTidakDitemukanException e) {

            throw new AssertionError(
                    "Pengujian File I/O gagal.", e
            );

        } finally {
            new File(namaFile).delete();
        }
    }
}
