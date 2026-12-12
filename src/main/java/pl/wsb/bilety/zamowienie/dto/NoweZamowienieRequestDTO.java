package pl.wsb.bilety.zamowienie.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class NoweZamowienieRequestDTO {

    @NotNull
    private Long klientId;

    @NotBlank
    @Size(max = 20)
    private String status;

    @NotNull
    @Positive
    @Digits(integer = 8, fraction = 2)
    private BigDecimal lacznaKwota;

    public NoweZamowienieRequestDTO() {
    }

    public Long getKlientId() { return klientId; }
    public void setKlientId(Long klientId) { this.klientId = klientId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public BigDecimal getLacznaKwota() { return lacznaKwota; }
    public void setLacznaKwota(BigDecimal lacznaKwota) { this.lacznaKwota = lacznaKwota; }
}