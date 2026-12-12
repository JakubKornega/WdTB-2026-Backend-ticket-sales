package pl.wsb.bilety.zamowienie.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import pl.wsb.bilety.zamowienie.entity.Zamowienie;

public class ZamowienieResponseDTO {

    private final Long id;
    private final String klient;
    private final LocalDateTime dataZamowienia;
    private final String status;
    private final BigDecimal lacznaKwota;

    public ZamowienieResponseDTO(Long id, String klient, LocalDateTime dataZamowienia,
                                 String status, BigDecimal lacznaKwota) {
        this.id = id;
        this.klient = klient;
        this.dataZamowienia = dataZamowienia;
        this.status = status;
        this.lacznaKwota = lacznaKwota;
    }

    // mapowanie encja -> DTO w jednym miejscu; wywołuje je serwis
    public static ZamowienieResponseDTO from(Zamowienie z) {
        return new ZamowienieResponseDTO(z.getId(), z.getKlient().getImieNazwisko(),
                z.getDataZamowienia(), z.getStatus(), z.getLacznaKwota());
    }

    public Long getId() { return id; }
    public String getKlient() { return klient; }
    public LocalDateTime getDataZamowienia() { return dataZamowienia; }
    public String getStatus() { return status; }
    public BigDecimal getLacznaKwota() { return lacznaKwota; }
}