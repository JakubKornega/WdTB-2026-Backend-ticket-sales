package pl.wsb.bilety.zamowienie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ZmianaStatusuRequestDTO {

    @NotBlank
    @Size(max = 20)
    private String status;

    public ZmianaStatusuRequestDTO() {
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}