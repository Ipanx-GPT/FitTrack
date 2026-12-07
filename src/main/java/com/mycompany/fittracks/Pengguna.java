package com.mycompany.fittracks;

import java.io.Serializable;

public class Pengguna implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String email;

    public Pengguna(String id, String nama) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID pengguna tidak boleh kosong.");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pengguna tidak boleh kosong.");
        }
        this.id = id.trim();
        this.nama = nama.trim();
        this.email = "";
    }

    public Pengguna(String id, String nama, String email) {
        this(id, nama);
        this.email = email == null ? "" : email.trim();
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getEmail() { return email == null ? "" : email; }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pengguna tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public void setEmail(String email) {
        this.email = email == null ? "" : email.trim();
    }

    @Override
    public String toString() {
        return id + " - " + nama + (getEmail().isEmpty() ? "" : " (" + getEmail() + ")");
    }
}
