package com.mycompany.fittracks;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransaksiFitTrack {
    public String catatLatihan(Pengguna pengguna, Latihan latihan) {
        if (pengguna == null || latihan == null) {
            throw new IllegalArgumentException("Pengguna dan latihan harus tersedia.");
        }

        String waktu = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String log = "================================\n"
                + "Waktu         : " + waktu + "\n"
                + "Nama pengguna : " + pengguna.getNama() + "\n"
                + "ID pengguna   : " + pengguna.getId() + "\n"
                + "Nama latihan  : " + latihan.getNama() + "\n"
                + "Jenis latihan : " + latihan.getJenis() + "\n"
                + "Durasi        : " + latihan.getDurasiMenit() + " menit\n"
                + "Intensitas    : " + latihan.getIntensitas() + "\n"
                + "Status        : BERHASIL DICATAT\n"
                + "================================\n\n";

        try (FileWriter penulis = new FileWriter("log_aktivitas.txt", true)) {
            penulis.write(log);
            return log;
        } catch (IOException e) {
            throw new IllegalStateException("Gagal menyimpan log: " + e.getMessage(), e);
        }
    }
}
