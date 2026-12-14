package com.mycompany.fittracks.view;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ChoiceDialog;

public class DialogHelper {

    public static void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static boolean tampilkanKonfirmasi(
            String judul, String pesan) {

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        Optional<ButtonType> hasil =
                alert.showAndWait();

        return hasil.isPresent()
                && hasil.get() == ButtonType.OK;
    }

    public static Optional<String> tampilkanInputTeks(
            String judul,
            String pesan,
            String nilaiAwal) {

        TextInputDialog dialog =
                new TextInputDialog(nilaiAwal);

        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        return dialog.showAndWait();
    }

    public static Optional<String> tampilkanPilihan(
            String judul,
            String pesan,
            String pilihanAwal,
            List<String> pilihan) {

        ChoiceDialog<String> dialog =
                new ChoiceDialog<>(pilihanAwal, pilihan);

        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        return dialog.showAndWait();
    }


    public static boolean konfirmasi(String judul, String pesan) {
        return tampilkanKonfirmasi(judul, pesan);
    }

    public static Optional<String> inputTeks(
            String judul, String pesan, String nilaiAwal) {
        return tampilkanInputTeks(judul, pesan, nilaiAwal);
    }

    public static Optional<String> pilihOpsi(
            String judul, String pesan, List<String> pilihan) {
        String awal = pilihan == null || pilihan.isEmpty()
                ? null : pilihan.get(0);
        return tampilkanPilihan(judul, pesan, awal, pilihan);
    }

}
