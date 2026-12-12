package pl.wsb.bilety.zamowienie.dto;

public class StatystykaBiletowDTO {

    private final String nazwaRodzaju;
    private final long liczbaPozycji;
    private final long lacznaLiczbaSztuk;

    public StatystykaBiletowDTO(String nazwaRodzaju, long liczbaPozycji, long lacznaLiczbaSztuk) {
        this.nazwaRodzaju = nazwaRodzaju;
        this.liczbaPozycji = liczbaPozycji;
        this.lacznaLiczbaSztuk = lacznaLiczbaSztuk;
    }

    public String getNazwaRodzaju() { return nazwaRodzaju; }
    public long getLiczbaPozycji() { return liczbaPozycji; }
    public long getLacznaLiczbaSztuk() { return lacznaLiczbaSztuk; }
}