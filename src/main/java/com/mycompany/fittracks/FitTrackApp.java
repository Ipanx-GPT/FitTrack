package com.mycompany.fittracks;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import java.util.List;

public class FitTrackApp extends Application {

    private Stage stage;
    private FitTrack fitTrack;

    private ListView<Latihan> daftarLatihan;
    private ObservableList<Latihan> dataLatihan;
    private TextField pencarian;
    private Label statistikLatihan;
    private Label statistikPengguna;
    private TextArea informasi;

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;
        fitTrack = new FitTrack();

        boolean tersedia = fitTrack.muatDataDariFile();

        if (!tersedia) {
            isiDataAwal();
        }

        stage.setTitle("FitTrack - Personal Fitness Tracker");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.centerOnScreen();

        tampilkanLogin();

        stage.setOnCloseRequest(event -> {
            fitTrack.simpanDataKeFile();
        });

        stage.show();
    }

    private void isiDataAwal() {

        fitTrack.tambahLatihan(
                new LatihanKekuatan(
                        "Bench Press", 30,
                        "Tinggi", "Dada", 40));

        fitTrack.tambahLatihan(
                new LatihanKardio(
                        "Lari Pagi", 25,
                        "Sedang", "Lari", 3.0));

        fitTrack.tambahLatihan(
                new LatihanFleksibilitas(
                        "Yoga", 20,
                        "Rendah", "Yoga", 8));

        fitTrack.tambahLatihan(
                new LatihanKekuatan(
                        "Squat", 20,
                        "Sedang", "Kaki", 25));

        fitTrack.tambahLatihan(
                new LatihanKardio(
                        "Bersepeda", 45,
                        "Sedang", "Sepeda", 10.5));

        fitTrack.tambahPengguna(
                new Pengguna("FT001", "Irfan Ahmad"));

        fitTrack.tambahPengguna(
                new Pengguna("FT002", "Nadia Putri"));

        fitTrack.tambahPengguna(
                new Pengguna("FT003", "Rian Saputra"));
    }

    private void tampilkanLogin() {

        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #172D46;");

        Label judul = new Label("FITTRACK");
        judul.setFont(Font.font("Arial", 32));
        judul.setTextFill(Color.WHITE);
        judul.setStyle("-fx-font-weight: bold;");

        Label subjudul = new Label(
                "PERSONAL FITNESS TRACKER");
        subjudul.setTextFill(Color.LIGHTGRAY);

        VBox form = new VBox(12);
        form.setMaxWidth(330);
        form.setPadding(new Insets(25));
        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;");

        Label welcome = new Label("Welcome Back!");
        welcome.setFont(Font.font("Arial", 22));
        welcome.setStyle("-fx-font-weight: bold;");

        TextField username = new TextField();
        username.setPromptText("Masukkan username");

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");

        Button masuk = new Button("MASUK");
        masuk.setMaxWidth(Double.MAX_VALUE);
        masuk.setStyle(
                "-fx-background-color: #2563A6;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12;");

        Label pesan = new Label();
        pesan.setTextFill(Color.RED);

        masuk.setOnAction(event -> {

            if (username.getText().equals("irfan")
                    && password.getText().equals("fittrack123")) {

                tampilkanDashboard();

            } else {
                pesan.setText("Username atau password salah!");
            }
        });

        password.setOnAction(event -> masuk.fire());

        form.getChildren().addAll(
                welcome,
                new Label("Username"),
                username,
                new Label("Password"),
                password,
                masuk,
                pesan
        );

        root.getChildren().addAll(
                judul, subjudul, form);

        Scene scene = new Scene(root, 1000, 650);

        stage.setScene(scene);
        stage.setTitle("FitTrack - Login");
        stage.setResizable(false);
        stage.centerOnScreen();
    }

    private void tampilkanDashboard() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F6FA;");

        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(25));
        sidebar.setPrefWidth(200);
        sidebar.setStyle("-fx-background-color: #172D46;");

        Label logo = new Label("FITTRACK");
        logo.setTextFill(Color.WHITE);
        logo.setFont(Font.font("Arial", 22));
        logo.setStyle("-fx-font-weight: bold;");

        Button dashboard = buatTombol("Dashboard");
        Button latihan = buatTombol("Data Latihan");
        Button tambah = buatTombol("Tambah Latihan");
        Button riwayat = buatTombol("Riwayat Aktivitas");
        Button logout = buatTombol("Logout");

        sidebar.getChildren().addAll(
                logo,
                dashboard,
                latihan,
                tambah,
                riwayat,
                new Label(""),
                logout
        );

        Label judul = new Label("Dashboard FitTrack");
        judul.setFont(Font.font("Arial", 26));
        judul.setStyle("-fx-font-weight: bold;");

        HBox header = new HBox(judul);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25));

        statistikLatihan = new Label();
        statistikPengguna = new Label();

        HBox statistik = new HBox(20);
        statistik.getChildren().addAll(
                buatKartu("Total Latihan", statistikLatihan),
                buatKartu("Total Pengguna", statistikPengguna)
        );

        pencarian = new TextField();
        pencarian.setPromptText("Cari nama latihan...");

        daftarLatihan = new ListView<>();
        dataLatihan = FXCollections.observableArrayList();

        daftarLatihan.setPrefHeight(280);

        daftarLatihan.setCellFactory(list -> new ListCell<Latihan>() {
            @Override
            protected void updateItem(Latihan item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(
                            item.getNama()
                            + " | " + item.getClass()
                                    .getSimpleName()
                            + " | " + item.getDurasiMenit()
                            + " menit"
                            + " | " + item.getIntensitas()
                    );
                }
            }
        });

        informasi = new TextArea();
        informasi.setEditable(false);
        informasi.setPromptText(
                "Pilih latihan untuk melihat detail.");
        informasi.setPrefRowCount(4);

        VBox konten = new VBox(18);
        konten.setPadding(new Insets(25));

        Label labelDaftar = new Label("Daftar Aktivitas Latihan");
        labelDaftar.setFont(Font.font("Arial", 18));
        labelDaftar.setStyle("-fx-font-weight: bold;");

        HBox tombolAksi = new HBox(10);
        Button detail = buatTombolAksi("Detail");
        Button hapus = buatTombolAksi("Hapus");

        tombolAksi.getChildren().addAll(detail, hapus);

        konten.getChildren().addAll(
                statistik,
                pencarian,
                labelDaftar,
                daftarLatihan,
                tombolAksi,
                new Label("Informasi Latihan"),
                informasi
        );

        root.setTop(header);
        root.setLeft(sidebar);
        root.setCenter(konten);

        dashboard.setOnAction(event -> perbaruiDashboard());

        latihan.setOnAction(event -> {
            perbaruiDashboard();
            daftarLatihan.requestFocus();
        });

        tambah.setOnAction(event -> tambahLatihan());

        riwayat.setOnAction(event -> tampilkanRiwayat());

        logout.setOnAction(event -> {
            fitTrack.simpanDataKeFile();
            tampilkanLogin();
        });

        pencarian.setOnKeyReleased(event -> cariLatihan());

        pencarian.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                pencarian.clear();
                perbaruiDashboard();
            }
        });

        daftarLatihan.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tampilkanDetail();
            }
        });

        detail.setOnAction(event -> tampilkanDetail());

        hapus.setOnAction(event -> hapusLatihan());

        masukDashboard(root);
        perbaruiDashboard();
    }

    private void masukDashboard(BorderPane root) {

        Scene scene = new Scene(root, 1100, 720);

        stage.setScene(scene);
        stage.setTitle("FitTrack - Dashboard");
        stage.setResizable(true);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.centerOnScreen();
    }

    private Button buatTombol(String teks) {

        Button tombol = new Button(teks);
        tombol.setMaxWidth(Double.MAX_VALUE);

        tombol.setStyle(
                "-fx-background-color: #294765;"
                + "-fx-text-fill: white;"
                + "-fx-padding: 12;"
                + "-fx-font-size: 13;");

        tombol.setOnMouseEntered(event ->
                tombol.setStyle(
                        "-fx-background-color: #2563A6;"
                        + "-fx-text-fill: white;"
                        + "-fx-padding: 12;"
                        + "-fx-font-size: 13;"));

        tombol.setOnMouseExited(event ->
                tombol.setStyle(
                        "-fx-background-color: #294765;"
                        + "-fx-text-fill: white;"
                        + "-fx-padding: 12;"
                        + "-fx-font-size: 13;"));

        return tombol;
    }

    private Button buatTombolAksi(String teks) {

        Button tombol = new Button(teks);

        tombol.setStyle(
                "-fx-background-color: #2563A6;"
                + "-fx-text-fill: white;"
                + "-fx-padding: 9 20;");

        return tombol;
    }

    private VBox buatKartu(String judul, Label nilai) {

        VBox kartu = new VBox(10);
        kartu.setPadding(new Insets(20));
        kartu.setPrefWidth(220);

        kartu.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 10;");

        Label nama = new Label(judul);
        nama.setTextFill(Color.GRAY);

        nilai.setFont(Font.font("Arial", 28));
        nilai.setStyle("-fx-font-weight: bold;");

        kartu.getChildren().addAll(nama, nilai);

        return kartu;
    }

    private void perbaruiDashboard() {

        dataLatihan.setAll(fitTrack.getDaftarLatihan());

        daftarLatihan.setItems(dataLatihan);

        statistikLatihan.setText(
                String.valueOf(fitTrack.getJumlahLatihan()));

        statistikPengguna.setText(
                String.valueOf(fitTrack.getJumlahPengguna()));
    }

    private void cariLatihan() {

        String kataKunci = pencarian.getText().toLowerCase();

        ObservableList<Latihan> hasil =
                FXCollections.observableArrayList();

        for (Latihan latihan : fitTrack.getDaftarLatihan()) {

            if (latihan.getNama()
                    .toLowerCase().contains(kataKunci)) {

                hasil.add(latihan);
            }
        }

        daftarLatihan.setItems(hasil);
    }

    private void tampilkanDetail() {

        Latihan latihan = daftarLatihan.getSelectionModel()
                .getSelectedItem();

        if (latihan == null) {
            tampilkanPesan("Pilih latihan terlebih dahulu.");
            return;
        }

        informasi.setText(
                "Nama Latihan : " + latihan.getNama()
                + "\nJenis        : "
                + latihan.getClass().getSimpleName()
                + "\nDurasi       : "
                + latihan.getDurasiMenit() + " menit"
                + "\nIntensitas   : " + latihan.getIntensitas()
                + "\n\nTarget:"
        );

        latihan.tampilkanTarget();
        latihan.aksiKhusus();
    }

    private void hapusLatihan() {

        Latihan latihan = daftarLatihan.getSelectionModel()
                .getSelectedItem();

        if (latihan == null) {
            tampilkanPesan("Pilih latihan yang ingin dihapus.");
            return;
        }

        Alert konfirmasi = new Alert(
                Alert.AlertType.CONFIRMATION);

        konfirmasi.setTitle("Hapus Latihan");
        konfirmasi.setHeaderText("Hapus " + latihan.getNama() + "?");
        konfirmasi.setContentText(
                "Data latihan akan dihapus secara permanen dari daftar.");

        konfirmasi.showAndWait().ifPresent(jawaban -> {

            if (jawaban == ButtonType.OK) {

                try {
                    fitTrack.hapusLatihan(latihan.getNama());
                    fitTrack.simpanDataKeFile();
                    perbaruiDashboard();
                    informasi.clear();

                    tampilkanPesan(
                            "Latihan berhasil dihapus.");

                } catch (LatihanTidakDitemukanException e) {
                    tampilkanPesan(e.getMessage());
                }
            }
        });
    }

    private void tambahLatihan() {

        Dialog<Latihan> dialog = new Dialog<>();

        dialog.setTitle("Tambah Latihan");
        dialog.setHeaderText("Masukkan Data Latihan Baru");

        ButtonType simpan = new ButtonType(
                "Simpan", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(
                simpan, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        ComboBox<String> jenis = new ComboBox<>();
        jenis.getItems().addAll(
                "Kekuatan", "Kardio", "Fleksibilitas");
        jenis.setValue("Kekuatan");

        TextField nama = new TextField();
        TextField durasi = new TextField();
        TextField intensitas = new TextField();
        TextField detail = new TextField();
        TextField nilai = new TextField();

        grid.addRow(0, new Label("Jenis"), jenis);
        grid.addRow(1, new Label("Nama"), nama);
        grid.addRow(2, new Label("Durasi (menit)"), durasi);
        grid.addRow(3, new Label("Intensitas"), intensitas);
        grid.addRow(4, new Label("Detail jenis"), detail);
        grid.addRow(5, new Label("Beban/Jarak/Gerakan"), nilai);

        jenis.setOnAction(event -> {
            String pilihan = jenis.getValue();

            if (pilihan.equals("Kekuatan")) {
                detail.setPromptText("Target otot");
                nilai.setPromptText("Beban kg");
            } else if (pilihan.equals("Kardio")) {
                detail.setPromptText("Jenis kardio");
                nilai.setPromptText("Jarak km");
            } else {
                detail.setPromptText("Jenis peregangan");
                nilai.setPromptText("Jumlah gerakan");
            }
        });

        detail.setPromptText("Target otot");
        nilai.setPromptText("Beban kg");

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(tombol -> {

            if (tombol == simpan) {

                try {

                    String namaLatihan = nama.getText();
                    int menit = Integer.parseInt(durasi.getText());
                    String tingkat = intensitas.getText();

                    if (jenis.getValue().equals("Kekuatan")) {

                        return new LatihanKekuatan(
                                namaLatihan, menit, tingkat,
                                detail.getText(),
                                Double.parseDouble(nilai.getText()));

                    } else if (jenis.getValue().equals("Kardio")) {

                        return new LatihanKardio(
                                namaLatihan, menit, tingkat,
                                detail.getText(),
                                Double.parseDouble(nilai.getText()));

                    } else {

                        return new LatihanFleksibilitas(
                                namaLatihan, menit, tingkat,
                                detail.getText(),
                                Integer.parseInt(nilai.getText()));
                    }

                } catch (NumberFormatException e) {

                    tampilkanPesan(
                            "Durasi dan nilai harus berupa angka.");

                } catch (IllegalArgumentException e) {

                    tampilkanPesan(e.getMessage());
                }
            }

            return null;
        });

        dialog.showAndWait().ifPresent(latihan -> {

            try {

                fitTrack.tambahLatihan(latihan);
                fitTrack.simpanDataKeFile();

                perbaruiDashboard();

                tampilkanPesan(
                        "Latihan berhasil ditambahkan.");

            } catch (IllegalArgumentException e) {
                tampilkanPesan(e.getMessage());
            }
        });
    }

    private void tampilkanRiwayat() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Riwayat Aktivitas");
        alert.setHeaderText("Log Aktivitas FitTrack");

        TextArea log = new TextArea();

        java.io.File file = new java.io.File(
                "log_aktivitas.txt");

        try {
            if (file.exists()) {
                log.setText(
                        java.nio.file.Files.readString(
                                file.toPath()));
            } else {
                log.setText("Belum ada riwayat aktivitas.");
            }
        } catch (java.io.IOException e) {
            log.setText("Gagal membaca riwayat.");
        }

        log.setEditable(false);
        log.setWrapText(true);

        alert.getDialogPane().setContent(log);
        alert.getDialogPane().setPrefSize(550, 450);

        alert.showAndWait();
    }

    private void tampilkanPesan(String pesan) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("FitTrack");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
