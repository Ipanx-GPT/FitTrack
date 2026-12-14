package com.mycompany.fittracks;

import com.mycompany.fittracks.model.Pengguna;
import com.mycompany.fittracks.model.LatihanKekuatan;
import com.mycompany.fittracks.model.LatihanKardio;
import com.mycompany.fittracks.model.LatihanFleksibilitas;
import com.mycompany.fittracks.model.FitTrack;
import com.mycompany.fittracks.view.DialogHelper;
import com.mycompany.fittracks.controller.DashboardController;
import java.io.FileNotFoundException;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import com.mycompany.fittracks.controller.LoginController;

public class FitTrackApp extends Application {

    private final FitTrack fitTrack = new FitTrack();
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;

        try {
            fitTrack.muatData("data_fittrack.dat");
        } catch (FileNotFoundException e) {
            isiDataAwal();
        } catch (IOException | ClassNotFoundException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR,
                    "Gagal memuat data", e.getMessage());
            isiDataAwal();
        }

        tampilkanLogin();
    }

    private void isiDataAwal() {
        fitTrack.tambahLatihan(new LatihanKekuatan(
                "Bench Press", 30, "Tinggi", "Dada", 40));
        fitTrack.tambahLatihan(new LatihanKardio(
                "Lari Pagi", 25, "Sedang", "Lari", 3.0));
        fitTrack.tambahLatihan(new LatihanFleksibilitas(
                "Yoga", 20, "Rendah", "Yoga", 8));
        fitTrack.tambahLatihan(new LatihanKekuatan(
                "Squat", 20, "Sedang", "Kaki", 25));
        fitTrack.tambahLatihan(new LatihanKardio(
                "Bersepeda", 45, "Sedang", "Sepeda", 10.5));

        fitTrack.tambahPengguna(new Pengguna("FT001", "Irfan Ahmad"));
        fitTrack.tambahPengguna(new Pengguna("FT002", "Nadia Putri"));
        fitTrack.tambahPengguna(new Pengguna("FT003", "Rian Saputra"));
    }
    
    
private void tampilkanLogin() {
    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/mycompany/fittracks/view/LoginView.fxml"));

        Parent root = loader.load();

        LoginController controller = loader.getController();
        controller.setData(fitTrack, this::tampilkanDashboard);

        stage.setTitle("FITTRACK - Login");
        stage.setScene(new Scene(root, 400, 450));
        stage.centerOnScreen();
        stage.show();

    } catch (IOException e) {
        DialogHelper.tampilkanAlert(
                Alert.AlertType.ERROR,
                "Gagal membuka login",
                e.getMessage());
        e.printStackTrace();
    }
}


    private void tampilkanDashboard(Pengguna pengguna) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/mycompany/fittracks/view/DashboardView.fxml"));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.setData(fitTrack, pengguna, this::logout);
            stage.setTitle("FITTRACK - Dashboard");
            stage.setScene(new Scene(root, 1100, 760));
            stage.setMinWidth(900);
            stage.setMinHeight(650);
            stage.centerOnScreen();
        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
            
            DialogHelper.tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Gagal membuka dashboard",
                    e.toString()
            );
}
    }

    private void logout() {
        simpanData();
        tampilkanLogin();
    }

    private void simpanData() {
        try {
            fitTrack.simpanData("data_fittrack.dat");
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(Alert.AlertType.ERROR,
                    "Gagal menyimpan data", e.getMessage());
        }
    }

    @Override
    public void stop() {
        simpanData();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
