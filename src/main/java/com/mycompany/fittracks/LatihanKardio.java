package com.mycompany.fittracks;

public class LatihanKardio extends Latihan {
    private static final long serialVersionUID = 1L;

    public LatihanKardio(String nama, int durasiMenit, String intensitas) {
        super(nama, durasiMenit, intensitas);
    }

    @Override
    public void aksiKhusus() {
        System.out.println("Fokus latihan kardio: menjaga kebugaran jantung dan pernapasan.");
    }
}
