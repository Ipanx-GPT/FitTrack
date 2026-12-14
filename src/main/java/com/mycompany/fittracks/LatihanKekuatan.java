
package com.mycompany.fittracks.model;

public class LatihanKekuatan extends Latihan {

    private static final long serialVersionUID = 1L;

    private String targetOtot;
    private double bebanKg;

    // Constructor sederhana
    public LatihanKekuatan(
            String nama,
            int durasiMenit,
            String intensitas) {

        this(nama, durasiMenit, intensitas, "Umum", 0);
    }

    // Constructor lengkap
    public LatihanKekuatan(
            String nama,
            int durasiMenit,
            String intensitas,
            String targetOtot,
            double bebanKg) {

        super(nama, durasiMenit, intensitas);

        setTargetOtot(targetOtot);
        setBebanKg(bebanKg);
    }

    // Getter target otot
    public String getTargetOtot() {
        return targetOtot;
    }

    // Setter target otot
    public void setTargetOtot(String targetOtot) {

        if (targetOtot == null || targetOtot.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Target otot tidak boleh kosong.");
        }

        this.targetOtot = targetOtot.trim();
    }

    // Getter beban
    public double getBebanKg() {
        return bebanKg;
    }

    // Setter beban
    public void setBebanKg(double bebanKg) {

        if (!Double.isFinite(bebanKg) || bebanKg < 0) {
            throw new IllegalArgumentException(
                    "Beban harus berupa angka positif atau nol.");
        }

        this.bebanKg = bebanKg;
    }

    // Menampilkan informasi latihan
    @Override
    public void tampilkanInfo() {

        System.out.println("\n[Latihan Kekuatan]");

        super.tampilkanInfo();

        System.out.println("Target otot: " + targetOtot);
        System.out.println("Beban      : " + bebanKg + " kg");
    }

    // Implementasi aksi khusus
    @Override
    public void aksiKhusus() {

        System.out.println(
                "Fokus pada teknik gerakan dan keselamatan "
                + "saat mengangkat beban.");
    }
}
