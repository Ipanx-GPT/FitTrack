package com.mycompany.fittracks;

public class LatihanKekuatan extends Latihan {
    private static final long serialVersionUID = 1L;

    public LatihanKekuatan(String nama, int durasiMenit, String intensitas) {
        super(nama, durasiMenit, intensitas);
    }

    @Override
    public void aksiKhusus() {
        System.out.println("Fokus latihan kekuatan: melatih kekuatan otot.");
    }
}
