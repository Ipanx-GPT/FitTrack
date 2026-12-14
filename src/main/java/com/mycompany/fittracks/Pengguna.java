
package com.mycompany.fittracks.model;

import java.io.Serializable;

public class Pengguna implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String email;

    // Constructor dengan ID dan nama
    public Pengguna(String id, String nama) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "ID pengguna tidak boleh kosong.");
        }

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama pengguna tidak boleh kosong.");
        }

        this.id = id.trim();
        this.nama = nama.trim();
        this.email = "";
    }

    // Constructor dengan ID, nama, dan email
    public Pengguna(String id, String nama, String email) {
        this(id, nama);
        setEmail(email);
    }

    // Getter ID
    public String getId() {
        return id;
    }

    // Getter nama
    public String getNama() {
        return nama;
    }

    // Getter email
    public String getEmail() {
        return email;
    }

    // Setter nama
    public void setNama(String nama) {

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama pengguna tidak boleh kosong.");
        }

        this.nama = nama.trim();
    }

    // Setter email
    public void setEmail(String email) {
        this.email = (email == null) ? "" : email.trim();
    }

    // Menampilkan informasi pengguna
    public void tampilkanInfo() {

        System.out.println("ID    : " + id);
        System.out.println("Nama  : " + nama);

        if (!email.isEmpty()) {
            System.out.println("Email : " + email);
        }
    }

    // Representasi objek dalam bentuk String
    @Override
    public String toString() {

        return id + " - " + nama
                + (email.isEmpty()
                        ? ""
                        : " (" + email + ")");
    }
}
