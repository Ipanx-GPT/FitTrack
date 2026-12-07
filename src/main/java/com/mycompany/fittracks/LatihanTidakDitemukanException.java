package com.mycompany.fittracks;

public class LatihanTidakDitemukanException extends Exception {
    private static final long serialVersionUID = 1L;

    public LatihanTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
