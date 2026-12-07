package com.mycompany.fittracks;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Latihan implements DapatDiberiTarget, DapatDilacak, Serializable {
    private static final long serialVersionUID = 1L;

    private String nama;
    private int durasiMenit;
    private String intensitas;
    private LocalDate tanggalTarget;
    private String catatan;
    private boolean favorit;

    public Latihan(String nama, int durasiMenit, String intensitas) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama latihan tidak boleh kosong.");
        }
        if (durasiMenit <= 0) {
            throw new IllegalArgumentException("Durasi harus lebih dari 0 menit.");
        }
        if (intensitas == null || intensitas.trim().isEmpty()) {
            throw new IllegalArgumentException("Intensitas harus dipilih.");
        }
        this.nama = nama.trim();
        this.durasiMenit = durasiMenit;
        this.intensitas = intensitas.trim();
        this.catatan = "";
        this.favorit = false;
    }

    public String getNama() { return nama; }
    public int getDurasiMenit() { return durasiMenit; }
    public String getIntensitas() { return intensitas; }
    public LocalDate getTanggalTarget() { return tanggalTarget; }
    public String getCatatan() { return catatan == null ? "" : catatan; }
    public boolean isFavorit() { return favorit; }

    public void setTanggalTarget(LocalDate tanggalTarget) { this.tanggalTarget = tanggalTarget; }
    public void setCatatan(String catatan) { this.catatan = catatan == null ? "" : catatan; }
    public void setFavorit(boolean favorit) { this.favorit = favorit; }

    public void tampilkanTarget() {
        System.out.println("Target durasi: " + durasiMenit + " menit.");
    }

    @Override
    public void catatAktivitas() {
        System.out.println("Aktivitas " + nama + " telah dicatat.");
    }

    public abstract void aksiKhusus();

    public String getJenis() {
        return getClass().getSimpleName().replace("Latihan", "");
    }

    @Override
    public String toString() {
        return nama + " | " + getJenis() + " | " + durasiMenit + " menit | " + intensitas;
    }
}
