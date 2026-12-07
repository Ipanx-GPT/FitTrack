package com.mycompany.fittracks;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FitTrackApp extends Application {
    private final FitTrack fitTrack = new FitTrack();
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        try {
            fitTrack.muatData("data_fittrack.dat");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Data awal belum dapat dimuat: " + e.getMessage());
        }
        tampilkanLogin();
    }

    private void tampilkanLogin() {
        Label judul = new Label("FITTRACK");
        judul.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        TextField tfId = new TextField();
        tfId.setPromptText("Masukkan ID pengguna");
        TextField tfNama = new TextField();
        tfNama.setPromptText("Masukkan nama pengguna");

        Button btnMasuk = new Button("Masuk");
        btnMasuk.setDefaultButton(true);
        btnMasuk.setOnAction(e -> {
            String id = tfId.getText().trim();
            String nama = tfNama.getText().trim();
            if (id.isEmpty() || nama.isEmpty()) {
                DialogHelper.tampilkanAlert(Alert.AlertType.WARNING,
                        "Data belum lengkap", "ID dan nama wajib diisi.");
                return;
            }

            Pengguna pengguna = fitTrack.cariPengguna(id);
            if (pengguna == null) {
                try {
                    pengguna = new Pengguna(id, nama);
                    fitTrack.tambahPengguna(pengguna);
                } catch (IllegalArgumentException ex) {
                    DialogHelper.tampilkanAlert(Alert.AlertType.ERROR, "Login gagal", ex.getMessage());
                    return;
                }
            } else if (!pengguna.getNama().equalsIgnoreCase(nama)) {
                DialogHelper.tampilkanAlert(Alert.AlertType.ERROR,
                        "Login gagal", "Nama tidak sesuai dengan ID yang terdaftar.");
                return;
            }
            tampilkanDashboard(pengguna);
        });

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(12);
        form.add(judul, 0, 0, 2, 1);
        form.add(new Label("ID Pengguna"), 0, 1);
        form.add(tfId, 1, 1);
        form.add(new Label("Nama"), 0, 2);
        form.add(tfNama, 1, 2);
        form.add(btnMasuk, 1, 3);
        form.setStyle("-fx-padding: 35; -fx-background-color: white;");

        stage.setTitle("FITTRACK - Login");
        stage.setScene(new Scene(form, 440, 280));
        stage.show();
    }

    private void tampilkanDashboard(Pengguna pengguna) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/fittracks/DashboardView.fxml"));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.setData(fitTrack, pengguna, this::tampilkanLogin);
            stage.setTitle("FITTRACK - Dashboard");
            stage.setScene(new Scene(root, 1100, 760));
            stage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR,
                    "Gagal membuka dashboard", e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            fitTrack.simpanData("data_fittrack.dat");
        } catch (IOException e) {
            System.err.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
