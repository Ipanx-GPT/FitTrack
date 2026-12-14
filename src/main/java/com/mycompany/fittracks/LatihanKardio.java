
package com.mycompany.fittracks.model;

public class LatihanKardio extends Latihan {

    private static final long serialVersionUID = 1L;

    private String jenisKardio;
    private double jarakKm;

    // Constructor sederhana
    public LatihanKardio(
            String nama,
            int durasiMenit,
            String intensitas) {

        this(nama, durasiMenit, intensitas, "Umum", 0);
    }

    // Constructor lengkap
    public LatihanKardio(
            String nama,
            int durasiMenit,
            String intensitas,
            String jenisKardio,
            double jarakKm) {

        super(nama, durasiMenit, intensitas);

        setJenisKardio(jenisKardio);
        setJarakKm(jarakKm);
    }

    // Getter jenis kardio
    public String getJenisKardio() {
        return jenisKardio;
    }

    // Setter jenis kardio
    public void setJenisKardio(String jenisKardio) {

        if (jenisKardio == null
                || jenisKardio.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Jenis kardio tidak boleh kosong.");
        }

        this.jenisKardio = jenisKardio.trim();
    }

    // Getter jarak
    public double getJarakKm() {
        return jarakKm;
    }

    // Setter jarak
    public void setJarakKm(double jarakKm) {

        if (!Double.isFinite(jarakKm) || jarakKm < 0) {

            throw new IllegalArgumentException(
                    "Jarak harus berupa angka positif atau nol.");
        }

        this.jarakKm = jarakKm;
    }

    // Menampilkan informasi latihan
    @Override
    public void tampilkanInfo() {

        System.out.println("\n[Latihan Kardio]");

        super.tampilkanInfo();

        System.out.println("Jenis kardio : " + jenisKardio);
        System.out.println("Jarak        : " + jarakKm + " km");
    }

    // Implementasi aksi khusus
    @Override
    public void aksiKhusus() {

        System.out.println(
                "Lakukan latihan kardio dengan menjaga "
                + "ritme pernapasan.");
    }
}
