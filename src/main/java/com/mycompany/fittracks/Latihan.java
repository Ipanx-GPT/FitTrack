
package com.mycompany.fittracks.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Latihan
        implements DapatDilacak, DapatDiberiTarget, Serializable {

    private static final long serialVersionUID = 1L;

    // Atribut private untuk menerapkan encapsulation
    private String nama;
    private int durasiMenit;
    private String intensitas;

    private LocalDate tanggalTarget;
    private String catatan;
    private boolean favorit;

    // Konstruktor
    public Latihan(String nama, int durasiMenit,
            String intensitas) {

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama latihan tidak boleh kosong.");
        }

        if (durasiMenit <= 0) {
            throw new IllegalArgumentException(
                    "Durasi harus lebih dari 0 menit.");
        }

        if (intensitas == null || intensitas.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Intensitas tidak boleh kosong.");
        }

        this.nama = nama.trim();
        this.durasiMenit = durasiMenit;
        this.intensitas = intensitas.trim();
    }

    // Getter dan setter nama
    public String getNama() {
        return nama;
    }

    // Getter dan setter durasi
    public int getDurasiMenit() {
        return durasiMenit;
    }

    public void setDurasiMenit(int durasiMenit) {

        if (durasiMenit <= 0) {
            throw new IllegalArgumentException(
                    "Durasi harus lebih dari 0 menit.");
        }

        this.durasiMenit = durasiMenit;
    }

    // Getter dan setter intensitas
    public String getIntensitas() {
        return intensitas;
    }

    public void setIntensitas(String intensitas) {

        if (intensitas == null || intensitas.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Intensitas tidak boleh kosong.");
        }

        this.intensitas = intensitas.trim();
    }

    // Getter dan setter tanggal target
    public LocalDate getTanggalTarget() {
        return tanggalTarget;
    }

    public void setTanggalTarget(LocalDate tanggalTarget) {
        this.tanggalTarget = tanggalTarget;
    }

    // Getter dan setter catatan
    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    // Getter dan setter favorit
    public boolean isFavorit() {
        return favorit;
    }

    public void setFavorit(boolean favorit) {
        this.favorit = favorit;
    }

    // Menampilkan informasi latihan
    public void tampilkanInfo() {

        System.out.println("Nama       : " + nama);
        System.out.println("Durasi     : " + durasiMenit + " menit");
        System.out.println("Intensitas : " + intensitas);

        if (tanggalTarget != null) {
            System.out.println("Target     : " + tanggalTarget);
        }

        if (catatan != null && !catatan.trim().isEmpty()) {
            System.out.println("Catatan    : " + catatan);
        }

        System.out.println("Favorit    : " + (favorit ? "Ya" : "Tidak"));
    }

    // Implementasi interface DapatDilacak
    @Override
    public void catatAktivitas() {

        System.out.println(
                "Aktivitas " + nama + " berhasil dicatat.");
    }

    // Implementasi interface DapatDiberiTarget
    @Override
    public void tampilkanTarget() {

        System.out.println(
                "Target latihan: " + durasiMenit + " menit.");
    }

    // Method abstract untuk class turunan
    public abstract void aksiKhusus();

    // Mengidentifikasi jenis latihan
    public String getJenis() {

        String jenis = getClass()
                .getSimpleName()
                .replace("Latihan", "");

        return jenis.isEmpty() ? "Umum" : jenis;
    }

    // Mengubah objek menjadi String
    @Override
    public String toString() {

        return nama + " | " + getJenis() + " | "
                + durasiMenit + " menit | " + intensitas;
    }
}
