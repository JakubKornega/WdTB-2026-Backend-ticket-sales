package pl.wsb.bilety.zamowienie.web;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.bilety.zamowienie.application.ZamowienieService;
import pl.wsb.bilety.zamowienie.dto.NoweZamowienieRequestDTO;
import pl.wsb.bilety.zamowienie.dto.StatystykaBiletowDTO;
import pl.wsb.bilety.zamowienie.dto.ZamowienieResponseDTO;
import pl.wsb.bilety.zamowienie.dto.ZmianaStatusuRequestDTO;

@RestController
@RequestMapping("/api/zamowienia")
public class ZamowienieController {

    private final ZamowienieService service;

    public ZamowienieController(ZamowienieService service) {
        this.service = service;
    }

    // GET /api/zamowienia : lista
    @GetMapping
    public List<ZamowienieResponseDTO> wszystkie() {
        return service.wszystkie();
    }

    // GET /api/zamowienia/1 : jeden element
    @GetMapping("/{id}")
    public ZamowienieResponseDTO poId(@PathVariable Long id) {
        return service.poId(id);
    }

    // GET /api/zamowienia/search?status=NOWE : wyszukiwanie
    @GetMapping("/search")
    public List<ZamowienieResponseDTO> szukaj(@RequestParam String status) {
        return service.szukajPoStatusie(status);
    }

    // GET /api/zamowienia/raport : raport sprzedaży biletów (pytanie P3 z LAB 04)
    @GetMapping("/raport")
    public List<StatystykaBiletowDTO> raport() {
        return service.raportSprzedazy();
    }

    // POST /api/zamowienia : składanie zamówienia, odpowiedź 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ZamowienieResponseDTO zloz(@Valid @RequestBody NoweZamowienieRequestDTO zadanie) {
        return service.zloz(zadanie);
    }

    // PATCH /api/zamowienia/1/status : zmiana jednego pola
    @PatchMapping("/{id}/status")
    public ZamowienieResponseDTO zmienStatus(@PathVariable Long id,
                                             @Valid @RequestBody ZmianaStatusuRequestDTO zadanie) {
        return service.zmienStatus(id, zadanie);
    }
}