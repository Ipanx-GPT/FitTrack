package com.mycompany.fittracks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class DashboardController {
    @FXML private Label lblPenggunaAktif;
    @FXML private TextField tfNamaLatihan;
    @FXML private TextField tfDurasi;
    @FXML private ComboBox<String> cbJenisLatihan;
    @FXML private ComboBox<String> cbIntensitas;
    @FXML private DatePicker dpTanggalTarget;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkFavorit;
    @FXML private TextField tfCariLatihan;
    @FXML private ListView<Latihan> lvLatihan;

    @FXML private TextField tfIdPengguna;
    @FXML private TextField tfNamaPengguna;
    @FXML private TextField tfEmail;
    @FXML private ListView<Pengguna> lvPengguna;

    @FXML private ComboBox<Pengguna> cbPenggunaAktivitas;
    @FXML private ComboBox<Latihan> cbLatihanAktivitas;
    @FXML private TextArea taRiwayat;

    private FitTrack fitTrack;
    private Pengguna penggunaAktif;
    private Consumer<Void> aksiLogout;
    private final TransaksiFitTrack transaksi = new TransaksiFitTrack();
    private final ObservableList<Latihan> modelLatihan = FXCollections.observableArrayList();
    private final ObservableList<Pengguna> modelPengguna = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        cbJenisLatihan.setItems(FXCollections.observableArrayList(
                "Kardio", "Kekuatan", "Fleksibilitas"));
        cbIntensitas.setItems(FXCollections.observableArrayList(
                "Rendah", "Sedang", "Tinggi"));
        lvLatihan.setItems(modelLatihan);
        lvPengguna.setItems(modelPengguna);

        tfCariLatihan.setOnKeyPressed(this::handleCariDenganKeyboard);
        lvLatihan.setOnMouseClicked(this::handleKlikDuaKaliLatihan);
    }

    public void setData(FitTrack fitTrack, Pengguna penggunaAktif, Runnable logout) {
        this.fitTrack = fitTrack;
        this.penggunaAktif = penggunaAktif;
        this.aksiLogout = v -> logout.run();
        lblPenggunaAktif.setText("Pengguna aktif: " + penggunaAktif.getNama());
        refreshData();
    }

    private void refreshData() {
        modelLatihan.setAll(fitTrack.getDaftarLatihan());
        modelPengguna.setAll(fitTrack.getDaftarPengguna());
        cbPenggunaAktivitas.setItems(FXCollections.observableArrayList(fitTrack.getDaftarPengguna()));
        cbLatihanAktivitas.setItems(FXCollections.observableArrayList(fitTrack.getDaftarLatihan()));
    }

    @FXML
    private void handleTambahLatihan(ActionEvent event) {
        try {
            String nama = tfNamaLatihan.getText().trim();
            if (nama.isEmpty()) throw new IllegalArgumentException("Nama latihan wajib diisi.");
            int durasi = Integer.parseInt(tfDurasi.getText().trim());
            String jenis = cbJenisLatihan.getValue();
            String intensitas = cbIntensitas.getValue();
            if (jenis == null || intensitas == null) {
                throw new IllegalArgumentException("Jenis dan intensitas latihan harus dipilih.");
            }

            Latihan latihan;
            switch (jenis) {
                case "Kardio" -> latihan = new LatihanKardio(nama, durasi, intensitas);
                case "Kekuatan" -> latihan = new LatihanKekuatan(nama, durasi, intensitas);
                default -> latihan = new LatihanFleksibilitas(nama, durasi, intensitas);
            }
            latihan.setTanggalTarget(dpTanggalTarget.getValue());
            latihan.setCatatan(taCatatan.getText());
            latihan.setFavorit(chkFavorit.isSelected());

            fitTrack.tambahLatihan(latihan);
            refreshData();
            resetFormLatihan();
            DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Berhasil", "Latihan berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR,
                    "Input tidak valid", "Durasi harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.WARNING,
                    "Periksa input", e.getMessage());
        }
    }

    @FXML
    private void handleHapusLatihan(ActionEvent event) {
        Latihan pilihan = lvLatihan.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            DialogHelper.tampilkanAlert(Alert.AlertType.WARNING,
                    "Belum memilih", "Pilih latihan yang ingin dihapus.");
            return;
        }
        if (DialogHelper.konfirmasi("Konfirmasi", "Hapus latihan " + pilihan.getNama() + "?")) {
            try {
                fitTrack.hapusLatihan(pilihan.getNama());
                refreshData();
                DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION,
                        "Berhasil", "Latihan berhasil dihapus.");
            } catch (LatihanTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Tidak ditemukan", e.getMessage());
            }
        }
    }

    @FXML
    private void handleCariLatihan(ActionEvent event) {
        String kata = tfCariLatihan.getText().trim();
        modelLatihan.setAll(fitTrack.cariLatihanMengandung(kata));
    }

    private void handleCariDenganKeyboard(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) handleCariLatihan(new ActionEvent());
    }

    private void handleKlikDuaKaliLatihan(MouseEvent event) {
        if (event.getClickCount() == 2) {
            Latihan latihan = lvLatihan.getSelectionModel().getSelectedItem();
            if (latihan != null) {
                String detail = "Nama: " + latihan.getNama()
                        + "\nJenis: " + latihan.getJenis()
                        + "\nDurasi: " + latihan.getDurasiMenit() + " menit"
                        + "\nIntensitas: " + latihan.getIntensitas()
                        + "\nTanggal target: " + latihan.getTanggalTarget()
                        + "\nFavorit: " + (latihan.isFavorit() ? "Ya" : "Tidak")
                        + "\nCatatan: " + latihan.getCatatan();
                DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION, "Detail Latihan", detail);
            }
        }
    }

    @FXML
    private void handleDaftarPengguna(ActionEvent event) {
        try {
            String id = tfIdPengguna.getText().trim();
            String nama = tfNamaPengguna.getText().trim();
            String email = tfEmail.getText().trim();

            if (id.isEmpty() || nama.isEmpty() || email.isEmpty()) {
                throw new IllegalArgumentException("Semua kolom pengguna wajib diisi.");
            }
            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
                throw new IllegalArgumentException("Format email tidak valid.");
            }

            fitTrack.tambahPengguna(new Pengguna(id, nama, email));
            refreshData();
            tfIdPengguna.clear();
            tfNamaPengguna.clear();
            tfEmail.clear();
            DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Berhasil", "Pengguna berhasil didaftarkan.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.WARNING, "Periksa input", e.getMessage());
        }
    }

    @FXML
    private void handleCatatAktivitas(ActionEvent event) {
        Pengguna pengguna = cbPenggunaAktivitas.getValue();
        Latihan latihan = cbLatihanAktivitas.getValue();
        if (pengguna == null || latihan == null) {
            DialogHelper.tampilkanAlert(Alert.AlertType.WARNING,
                    "Data belum lengkap", "Pilih pengguna dan latihan terlebih dahulu.");
            return;
        }
        try {
            String hasil = transaksi.catatLatihan(pengguna, latihan);
            taRiwayat.appendText(hasil);
            DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION, "Transaksi berhasil", hasil);
        } catch (RuntimeException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Gagal mencatat", e.getMessage());
        }
    }

    @FXML
    private void handleSimpanData(ActionEvent event) {
        try {
            fitTrack.simpanData("data_fittrack.dat");
            DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Data tersimpan", "Data berhasil disimpan ke data_fittrack.dat.");
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Gagal menyimpan", e.getMessage());
        }
    }

    @FXML
    private void handleMuatData(ActionEvent event) {
        try {
            fitTrack.muatData("data_fittrack.dat");
            refreshData();
            DialogHelper.tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Data dimuat", "Data berhasil dimuat.");
        } catch (IOException | ClassNotFoundException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Gagal memuat", e.getMessage());
        }
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        Path path = Path.of("log_aktivitas.txt");
        try {
            if (!Files.exists(path)) {
                taRiwayat.setText("Belum ada file log aktivitas.");
                return;
            }
            taRiwayat.setText(Files.readString(path));
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Gagal membaca log", e.getMessage());
        }
    }

    @FXML
    private void handlePilihJenisDenganDialog(ActionEvent event) {
        Optional<String> pilihan = DialogHelper.pilihOpsi(
                "Pilih jenis latihan", "Jenis latihan:",
                List.of("Kardio", "Kekuatan", "Fleksibilitas"));
        pilihan.ifPresent(cbJenisLatihan::setValue);
    }

    @FXML
    private void handleEditCatatan(ActionEvent event) {
        Latihan pilihan = lvLatihan.getSelectionModel().getSelectedItem();
        if (pilihan == null) {
            DialogHelper.tampilkanAlert(Alert.AlertType.WARNING,
                    "Belum memilih", "Pilih latihan terlebih dahulu.");
            return;
        }
        DialogHelper.inputTeks("Ubah catatan", "Masukkan catatan:", pilihan.getCatatan())
                .ifPresent(pilihan::setCatatan);
        lvLatihan.refresh();
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        if (DialogHelper.konfirmasi("Keluar", "Apakah kamu yakin ingin logout?")) {
            aksiLogout.accept(null);
        }
    }

    private void resetFormLatihan() {
        tfNamaLatihan.clear();
        tfDurasi.clear();
        cbJenisLatihan.getSelectionModel().clearSelection();
        cbIntensitas.getSelectionModel().clearSelection();
        dpTanggalTarget.setValue(null);
        taCatatan.clear();
        chkFavorit.setSelected(false);
    }
}
