
package com.mycompany.fittracks.controller;

import com.mycompany.fittracks.model.FitTrack;
import com.mycompany.fittracks.model.Latihan;
import com.mycompany.fittracks.model.LatihanFleksibilitas;
import com.mycompany.fittracks.model.LatihanKardio;
import com.mycompany.fittracks.model.LatihanKekuatan;
import com.mycompany.fittracks.model.Pengguna;
import com.mycompany.fittracks.model.TransaksiFitTrack;
import com.mycompany.fittracks.view.DialogHelper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;

public class DashboardController {

    // ==============================
    // LABEL PENGGUNA AKTIF
    // ==============================

    @FXML
    private Label lblPenggunaAktif;

    // ==============================
    // FORM LATIHAN
    // ==============================

    @FXML
    private TextField tfNamaLatihan;

    @FXML
    private TextField tfDurasi;

    @FXML
    private ComboBox<String> cbJenisLatihan;

    @FXML
    private ComboBox<String> cbIntensitas;

    @FXML
    private TextField tfDetailJenis;

    @FXML
    private TextField tfNilaiJenis;

    @FXML
    private DatePicker dpTanggalTarget;

    @FXML
    private TextArea taCatatan;

    @FXML
    private CheckBox chkFavorit;

    @FXML
    private TextField tfCariLatihan;

    @FXML
    private ListView<Latihan> lvLatihan;

    // ==============================
    // FORM PENGGUNA
    // ==============================

    @FXML
    private TextField tfIdPengguna;

    @FXML
    private TextField tfNamaPengguna;

    @FXML
    private TextField tfEmail;

    @FXML
    private ListView<Pengguna> lvPengguna;

    // ==============================
    // FORM TRANSAKSI
    // ==============================

    @FXML
    private ComboBox<Pengguna> cbPenggunaAktivitas;

    @FXML
    private ComboBox<Latihan> cbLatihanAktivitas;

    @FXML
    private TextArea taRiwayat;

    // ==============================
    // ATRIBUT
    // ==============================

    private FitTrack fitTrack;

    private Pengguna penggunaAktif;

    private Runnable aksiLogout;

    private final TransaksiFitTrack transaksi =
            new TransaksiFitTrack();

    private final ObservableList<Latihan> modelLatihan =
            FXCollections.observableArrayList();

    private final ObservableList<Pengguna> modelPengguna =
            FXCollections.observableArrayList();

    // ==============================
    // INITIALIZE
    // ==============================

    @FXML
    public void initialize() {

        cbJenisLatihan.setItems(
                FXCollections.observableArrayList(
                        "Kardio",
                        "Kekuatan",
                        "Fleksibilitas"
                )
        );

        cbIntensitas.setItems(
                FXCollections.observableArrayList(
                        "Rendah",
                        "Sedang",
                        "Tinggi"
                )
        );

        lvLatihan.setItems(modelLatihan);

        lvPengguna.setItems(modelPengguna);

        cbJenisLatihan.setOnAction(event -> {

            String jenis = cbJenisLatihan.getValue();

            if (jenis == null) {
                return;
            }

            switch (jenis) {

                case "Kardio" ->
                        tfDetailJenis.setPromptText(
                                "Contoh: Lari, Bersepeda"
                        );

                case "Kekuatan" ->
                        tfDetailJenis.setPromptText(
                                "Contoh: Dada, Kaki"
                        );

                case "Fleksibilitas" ->
                        tfDetailJenis.setPromptText(
                                "Contoh: Yoga, Peregangan"
                        );

                default ->
                        tfDetailJenis.setPromptText(
                                "Masukkan detail latihan"
                        );
            }
        });

        tfCariLatihan.setOnAction(event ->
                handleCariLatihan()
        );

        lvLatihan.setOnMouseClicked(event -> {

            if (event.getButton() == MouseButton.PRIMARY
                    && event.getClickCount() == 2) {

                handleDetailLatihan();
            }
        });
    }

    // ==============================
    // SET DATA
    // ==============================

    public void setData(
            FitTrack fitTrack,
            Pengguna penggunaAktif,
            Runnable aksiLogout) {

        if (fitTrack == null
                || penggunaAktif == null
                || aksiLogout == null) {

            throw new IllegalArgumentException(
                    "Data dashboard tidak boleh kosong."
            );
        }

        this.fitTrack = fitTrack;
        this.penggunaAktif = penggunaAktif;
        this.aksiLogout = aksiLogout;

        lblPenggunaAktif.setText(
                "Selamat datang, "
                + penggunaAktif.getNama()
        );

        refreshData();
    }

    // ==============================
    // REFRESH DATA
    // ==============================

    private void refreshData() {

        if (fitTrack == null) {
            return;
        }

        modelLatihan.setAll(
                fitTrack.getDaftarLatihan()
        );

        modelPengguna.setAll(
                fitTrack.getDaftarPengguna()
        );

        cbPenggunaAktivitas.setItems(
                FXCollections.observableArrayList(
                        fitTrack.getDaftarPengguna()
                )
        );

        cbLatihanAktivitas.setItems(
                FXCollections.observableArrayList(
                        fitTrack.getDaftarLatihan()
                )
        );
    }

    // ==============================
    // TAMBAH LATIHAN
    // ==============================

    @FXML
    private void handleTambahLatihan() {

        try {

            String nama = tfNamaLatihan.getText().trim();

            String durasiText = tfDurasi.getText().trim();

            String jenis = cbJenisLatihan.getValue();

            String intensitas = cbIntensitas.getValue();

            String detailJenis =
                    tfDetailJenis.getText().trim();

            String nilaiText =
                    tfNilaiJenis.getText().trim();

            if (nama.isEmpty()
                    || durasiText.isEmpty()
                    || jenis == null
                    || intensitas == null
                    || detailJenis.isEmpty()
                    || nilaiText.isEmpty()) {

                DialogHelper.tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Lengkapi seluruh data latihan."
                );

                return;
            }

            int durasi = Integer.parseInt(durasiText);

            if (durasi <= 0) {
                throw new IllegalArgumentException(
                        "Durasi harus lebih dari 0 menit."
                );
            }

            Latihan latihan;

            switch (jenis) {

                case "Kardio":

                    double jarak =
                            Double.parseDouble(nilaiText);

                    latihan = new LatihanKardio(
                            nama,
                            durasi,
                            intensitas,
                            detailJenis,
                            jarak
                    );

                    break;

                case "Kekuatan":

                    double beban =
                            Double.parseDouble(nilaiText);

                    latihan = new LatihanKekuatan(
                            nama,
                            durasi,
                            intensitas,
                            detailJenis,
                            beban
                    );

                    break;

                case "Fleksibilitas":

                    int jumlahGerakan =
                            Integer.parseInt(nilaiText);

                    latihan = new LatihanFleksibilitas(
                            nama,
                            durasi,
                            intensitas,
                            detailJenis,
                            jumlahGerakan
                    );

                    break;

                default:

                    throw new IllegalArgumentException(
                            "Jenis latihan tidak valid."
                    );
            }

            LocalDate tanggalTarget =
                    dpTanggalTarget.getValue();

            if (tanggalTarget != null) {
                latihan.setTanggalTarget(tanggalTarget);
            }

            latihan.setCatatan(
                    taCatatan.getText().trim()
            );

            latihan.setFavorit(
                    chkFavorit.isSelected()
            );

            fitTrack.tambahLatihan(latihan);

            refreshData();

            resetFormLatihan();

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Latihan berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Input",
                    "Durasi atau nilai latihan harus berupa angka yang valid."
            );

        } catch (IllegalArgumentException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // HAPUS LATIHAN
    // ==============================

    @FXML
    private void handleHapusLatihan() {

        Latihan pilihan =
                lvLatihan.getSelectionModel().getSelectedItem();

        if (pilihan == null) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Pilih latihan yang ingin dihapus."
            );

            return;
        }

        boolean konfirmasi = DialogHelper.konfirmasi(
                "Konfirmasi Hapus",
                "Apakah Anda yakin ingin menghapus latihan "
                + pilihan.getNama() + "?"
        );

        if (!konfirmasi) {
            return;
        }

        try {

            fitTrack.hapusLatihan(pilihan);

            refreshData();

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Latihan berhasil dihapus."
            );

        } catch (IllegalArgumentException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // CARI LATIHAN
    // ==============================

    @FXML
    private void handleCariLatihan() {

        String kataKunci =
                tfCariLatihan.getText().trim();

        if (kataKunci.isEmpty()) {

            modelLatihan.setAll(
                    fitTrack.getDaftarLatihan()
            );

            return;
        }

        try {

            modelLatihan.setAll(
                    fitTrack.cariLatihanMengandung(
                            kataKunci
                    )
            );

            if (modelLatihan.isEmpty()) {

                DialogHelper.tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Informasi",
                        "Latihan tidak ditemukan."
                );
            }

        } catch (IllegalArgumentException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // DETAIL LATIHAN
    // ==============================

    @FXML
    private void handleDetailLatihan() {

        Latihan pilihan =
                lvLatihan.getSelectionModel().getSelectedItem();

        if (pilihan == null) {
            return;
        }

        String detail =
                "Nama Latihan: " + pilihan.getNama()
                + "\nJenis: " + pilihan.getJenis()
                + "\nDurasi: " + pilihan.getDurasiMenit()
                + " menit"
                + "\nIntensitas: " + pilihan.getIntensitas()
                + "\nTanggal Target: "
                + (pilihan.getTanggalTarget() == null
                        ? "Belum ditentukan"
                        : pilihan.getTanggalTarget())
                + "\nFavorit: "
                + (pilihan.isFavorit() ? "Ya" : "Tidak")
                + "\nCatatan: "
                + (pilihan.getCatatan() == null
                        ? "-"
                        : pilihan.getCatatan());

        DialogHelper.tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Detail Latihan",
                detail
        );
    }

    // ==============================
    // DAFTAR PENGGUNA
    // ==============================

    @FXML
    private void handleDaftarPengguna() {

        try {

            String id =
                    tfIdPengguna.getText().trim();

            String nama =
                    tfNamaPengguna.getText().trim();

            String email =
                    tfEmail.getText().trim();

            if (id.isEmpty()
                    || nama.isEmpty()
                    || email.isEmpty()) {

                DialogHelper.tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Lengkapi seluruh data pengguna."
                );

                return;
            }

            if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                DialogHelper.tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Format email tidak valid."
                );

                return;
            }

            Pengguna pengguna = new Pengguna(
                    id,
                    nama,
                    email
            );

            fitTrack.tambahPengguna(pengguna);

            refreshData();

            tfIdPengguna.clear();
            tfNamaPengguna.clear();
            tfEmail.clear();

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Pengguna berhasil didaftarkan."
            );

        } catch (IllegalArgumentException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // CATAT AKTIVITAS
    // ==============================

    @FXML
    private void handleCatatAktivitas() {

        Pengguna pengguna =
                cbPenggunaAktivitas.getValue();

        Latihan latihan =
                cbLatihanAktivitas.getValue();

        if (pengguna == null || latihan == null) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Pilih pengguna dan latihan terlebih dahulu."
            );

            return;
        }

        try {

            String hasil = transaksi.catatLatihan(
                    pengguna,
                    latihan
            );

            taRiwayat.appendText(
                    hasil + System.lineSeparator()
                            + "--------------------------"
                            + System.lineSeparator()
            );

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Aktivitas berhasil dicatat."
            );

        } catch (RuntimeException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // SIMPAN DATA
    // ==============================

    @FXML
    private void handleSimpanData() {

        try {

            fitTrack.simpanData(
                    "data_fittrack.dat"
            );

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data berhasil disimpan."
            );

        } catch (IOException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Penyimpanan",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // MUAT DATA
    // ==============================

    @FXML
    private void handleMuatData() {

        try {

            fitTrack.muatData(
                    "data_fittrack.dat"
            );

            refreshData();

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data berhasil dimuat."
            );

        } catch (IOException
                | ClassNotFoundException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Memuat Data",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // MUAT LOG AKTIVITAS
    // ==============================

    @FXML
    private void handleMuatLog() {

        try {

            Path path = Path.of("log_aktivitas.txt");

            if (!Files.exists(path)) {

                DialogHelper.tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Informasi",
                        "File log aktivitas belum tersedia."
                );

                return;
            }

            String isiLog = Files.readString(path);

            taRiwayat.setText(isiLog);

        } catch (IOException e) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Membaca Log",
                    e.getMessage()
            );
        }
    }

    // ==============================
    // PILIH JENIS LATIHAN
    // ==============================

    @FXML
    private void handlePilihJenisDenganDialog() {

        Optional<String> pilihan =
                DialogHelper.pilihOpsi(
                        "Pilih Jenis Latihan",
                        "Silakan pilih jenis latihan:",
                        List.of(
                                "Kardio",
                                "Kekuatan",
                                "Fleksibilitas"
                        )
                );

        pilihan.ifPresent(
                cbJenisLatihan::setValue
        );
    }

    // ==============================
    // EDIT CATATAN
    // ==============================

    @FXML
    private void handleEditCatatan() {

        Latihan pilihan =
                lvLatihan.getSelectionModel().getSelectedItem();

        if (pilihan == null) {

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Pilih latihan terlebih dahulu."
            );

            return;
        }

        DialogHelper.inputTeks(
                "Edit Catatan",
                "Masukkan catatan latihan:",
                pilihan.getCatatan() == null
                        ? ""
                        : pilihan.getCatatan()
        ).ifPresent(catatan -> {

            pilihan.setCatatan(catatan);

            refreshData();

            DialogHelper.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Catatan berhasil diperbarui."
            );
        });
    }

    // ==============================
    // LOGOUT
    // ==============================

    @FXML
    private void handleLogout() {

        boolean konfirmasi = DialogHelper.konfirmasi(
                "Konfirmasi Logout",
                "Apakah Anda yakin ingin keluar?"
        );

        if (konfirmasi) {
            aksiLogout.run();
        }
    }

    // ==============================
    // RESET FORM LATIHAN
    // ==============================

    private void resetFormLatihan() {

        tfNamaLatihan.clear();
        tfDurasi.clear();
        cbJenisLatihan.setValue(null);
        cbIntensitas.setValue(null);
        tfDetailJenis.clear();
        tfNilaiJenis.clear();
        dpTanggalTarget.setValue(null);
        taCatatan.clear();
        chkFavorit.setSelected(false);
    }
}
