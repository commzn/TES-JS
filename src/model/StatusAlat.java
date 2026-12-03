package model;

public enum StatusAlat {
    TERSEDIA,
    DIPINJAM;

    public boolean sedangDiluar() {
        return this == DIPINJAM;
    }
}
