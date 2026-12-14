
package com.mycompany.fittracks.model;

import com.mycompany.fittracks.model.Pengguna;
import com.mycompany.fittracks.model.Latihan;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransaksiFitTrack {

    public String catatLatihan(
            Pengguna pengguna, Latihan latihan) {

        if (pengguna == null || latihan == null) {
            throw new IllegalArgumentException(
                    "Pengguna dan latihan harus tersedia.");
        }

        String waktu = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss"));

        String log =
                "================================\n"
                + "Waktu         : " + waktu + "\n"
                + "Nama pengguna : " + pengguna.getNama() + "\n"
                + "ID pengguna   : " + pengguna.getId() + "\n"
                + "Nama latihan  : " + latihan.getNama() + "\n"
                + "Durasi        : " + latihan.getDurasiMenit()
                + " menit\n"
                + "Intensitas    : " + latihan.getIntensitas()
                + "\n"
                + "Status        : BERHASIL DICATAT\n"
                + "================================\n\n";

        System.out.println("\n===== TRANSAKSI LATIHAN =====");
        System.out.println(log);

        try (FileWriter penulis =
                new FileWriter("log_aktivitas.txt", true)) {

            penulis.write(log);

            System.out.println(
                    "Log berhasil disimpan ke file.");

            System.out.println("=============================");

            // Mengembalikan informasi transaksi
            return log;

        } catch (IOException e) {

            System.out.println(
                    "Gagal menulis log: " + e.getMessage());

            return "Latihan berhasil diproses, tetapi "
                    + "gagal menyimpan log: "
                    + e.getMessage();
        }
    }
}
