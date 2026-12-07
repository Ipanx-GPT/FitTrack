package com.mycompany.fittracks;

public class LatihanFleksibilitas extends Latihan {
    private static final long serialVersionUID = 1L;

    public LatihanFleksibilitas(String nama, int durasiMenit, String intensitas) {
        super(nama, durasiMenit, intensitas);
    }

    @Override
    public void aksiKhusus() {
        System.out.println("Fokus latihan fleksibilitas: menjaga kelenturan tubuh.");
    }
}
