package model;

public enum StatusAlat {
    TERSEDIA("Tersedia"),
    DIPINJAM("Dipinjam");

    private final String label;

    StatusAlat(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean sedangDiluar() {
        return this == DIPINJAM;
    }
}
