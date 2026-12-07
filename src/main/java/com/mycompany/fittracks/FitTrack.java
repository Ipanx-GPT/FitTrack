package com.mycompany.fittracks;

import java.io.*;
import java.util.*;

public class FitTrack {
    private final List<Latihan> daftarLatihan = new ArrayList<>();
    private final Map<String, Pengguna> daftarPengguna = new LinkedHashMap<>();

    public void tambahLatihan(Latihan latihan) {
        if (latihan == null) throw new IllegalArgumentException("Latihan tidak boleh null.");
        boolean duplikat = daftarLatihan.stream()
                .anyMatch(l -> l.getNama().equalsIgnoreCase(latihan.getNama()));
        if (duplikat) throw new IllegalArgumentException("Nama latihan sudah terdaftar.");
        daftarLatihan.add(latihan);
    }

    public void hapusLatihan(String nama) throws LatihanTidakDitemukanException {
        Latihan latihan = cariLatihan(nama);
        daftarLatihan.remove(latihan);
    }

    public Latihan cariLatihan(String nama) throws LatihanTidakDitemukanException {
        if (nama == null) throw new LatihanTidakDitemukanException("Nama latihan tidak ditemukan.");
        return daftarLatihan.stream()
                .filter(l -> l.getNama().equalsIgnoreCase(nama.trim()))
                .findFirst()
                .orElseThrow(() -> new LatihanTidakDitemukanException(
                        "Latihan \"" + nama + "\" tidak ditemukan."));
    }

    public List<Latihan> cariLatihanMengandung(String kataKunci) {
        String kunci = kataKunci == null ? "" : kataKunci.toLowerCase();
        List<Latihan> hasil = new ArrayList<>();
        for (Latihan latihan : daftarLatihan) {
            if (latihan.getNama().toLowerCase().contains(kunci)) hasil.add(latihan);
        }
        return hasil;
    }

    public void tambahPengguna(Pengguna pengguna) {
        if (pengguna == null) throw new IllegalArgumentException("Pengguna tidak boleh null.");
        if (daftarPengguna.containsKey(pengguna.getId())) {
            throw new IllegalArgumentException("ID pengguna sudah terdaftar.");
        }
        daftarPengguna.put(pengguna.getId(), pengguna);
    }

    public Pengguna cariPengguna(String id) {
        return daftarPengguna.get(id);
    }

    public List<Latihan> getDaftarLatihan() {
        return Collections.unmodifiableList(daftarLatihan);
    }

    public List<Pengguna> getDaftarPengguna() {
        return Collections.unmodifiableList(new ArrayList<>(daftarPengguna.values()));
    }

    public void simpanData(String namaFile) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(namaFile))) {
            out.writeObject(new ArrayList<>(daftarLatihan));
            out.writeObject(new LinkedHashMap<>(daftarPengguna));
        }
    }

    @SuppressWarnings("unchecked")
    public void muatData(String namaFile) throws IOException, ClassNotFoundException {
        File file = new File(namaFile);
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            daftarLatihan.clear();
            daftarPengguna.clear();
            daftarLatihan.addAll((List<Latihan>) in.readObject());
            daftarPengguna.putAll((Map<String, Pengguna>) in.readObject());
        }
    }
}
