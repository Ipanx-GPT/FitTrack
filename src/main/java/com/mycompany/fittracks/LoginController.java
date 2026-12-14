
package com.mycompany.fittracks.controller;

import com.mycompany.fittracks.model.FitTrack;
import com.mycompany.fittracks.model.Pengguna;

import java.io.IOException;
import java.util.function.Consumer;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField idField;

    @FXML
    private TextField namaField;

    @FXML
    private Label pesanLabel;

    private FitTrack fitTrack;
    private Consumer<Pengguna> aksiLogin;

    // Menerima data dari aplikasi utama
    public void setData(
            FitTrack fitTrack,
            Consumer<Pengguna> aksiLogin) {

        if (fitTrack == null || aksiLogin == null) {
            throw new IllegalArgumentException(
                    "Data login tidak boleh kosong.");
        }

        this.fitTrack = fitTrack;
        this.aksiLogin = aksiLogin;
    }

    // Proses login
    @FXML
    private void masuk() {

        if (fitTrack == null || aksiLogin == null) {
            pesanLabel.setText(
                    "Sistem login belum siap.");
            return;
        }

        String id = idField.getText().trim();
        String nama = namaField.getText().trim();

        // Validasi input
        if (id.isEmpty() || nama.isEmpty()) {
            pesanLabel.setText(
                    "ID dan nama pengguna wajib diisi!");
            return;
        }

        Pengguna pengguna = null;

        // Mencari pengguna berdasarkan ID
        for (Pengguna data : fitTrack.getDaftarPengguna()) {

            if (data.getId().equalsIgnoreCase(id)) {
                pengguna = data;
                break;
            }
        }

        // Jika pengguna sudah terdaftar
        if (pengguna != null) {

            if (!pengguna.getNama().equalsIgnoreCase(nama)) {
                pesanLabel.setText(
                        "Nama tidak sesuai dengan ID!");
                return;
            }

        } else {

            // Jika pengguna belum terdaftar
            try {

                pengguna = new Pengguna(id, nama);

                fitTrack.tambahPengguna(pengguna);

                try {
                    fitTrack.simpanData("data_fittrack.dat");

                } catch (IOException e) {
                    pesanLabel.setText(
                            "Login berhasil, tetapi data gagal disimpan: "
                            + e.getMessage());
                }

            } catch (IllegalArgumentException e) {

                pesanLabel.setText(e.getMessage());
                return;
            }
        }

        // Menjalankan aksi setelah login berhasil
        aksiLogin.accept(pengguna);
    }
}
