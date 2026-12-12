package pl.wsb.bilety.zamowienie.application;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.bilety.klient.entity.Klient;
import pl.wsb.bilety.klient.repository.KlientRepository;
import pl.wsb.bilety.zamowienie.dto.NoweZamowienieRequestDTO;
import pl.wsb.bilety.zamowienie.dto.StatystykaBiletowDTO;
import pl.wsb.bilety.zamowienie.dto.ZamowienieResponseDTO;
import pl.wsb.bilety.zamowienie.dto.ZmianaStatusuRequestDTO;
import pl.wsb.bilety.zamowienie.entity.Zamowienie;
import pl.wsb.bilety.zamowienie.repository.PozycjaZamowieniaRepository;
import pl.wsb.bilety.zamowienie.repository.ZamowienieRepository;

@Service
@Transactional(readOnly = true)
public class ZamowienieService {

    private final ZamowienieRepository zamowienia;
    private final KlientRepository klienci;
    private final PozycjaZamowieniaRepository pozycje;

    // Spring sam wstrzyknie wszystkie trzy repozytoria
    public ZamowienieService(ZamowienieRepository zamowienia, KlientRepository klienci,
                             PozycjaZamowieniaRepository pozycje) {
        this.zamowienia = zamowienia;
        this.klienci = klienci;
        this.pozycje = pozycje;
    }

    public List<ZamowienieResponseDTO> wszystkie() {
        return zamowienia.findAll().stream().map(ZamowienieResponseDTO::from).toList();
    }

    public ZamowienieResponseDTO poId(Long id) {
        return ZamowienieResponseDTO.from(znajdz(id));
    }

    public List<ZamowienieResponseDTO> szukajPoStatusie(String status) {
        return zamowienia.findByStatusIgnoreCase(status).stream()
                .map(ZamowienieResponseDTO::from).toList();
    }

    // raport z pytania P3 (GROUP BY) z LAB 04
    public List<StatystykaBiletowDTO> raportSprzedazy() {
        return pozycje.znajdzNajlepiejSprzedajaceSieBilety().stream()
                .map(s -> new StatystykaBiletowDTO(s.getNazwaRodzaju(), s.getLiczbaPozycji(),
                        s.getLacznaLiczbaSztuk() == null ? 0L : s.getLacznaLiczbaSztuk()))
                .toList();
    }

    @Transactional
    public ZamowienieResponseDTO zloz(NoweZamowienieRequestDTO zadanie) {
        Klient klient = klienci.findById(zadanie.getKlientId())
                .orElseThrow(() -> new KlientNieZnalezionyException(zadanie.getKlientId()));
        Zamowienie zapisane = zamowienia.save(new Zamowienie(klient, LocalDateTime.now(),
                zadanie.getStatus(), zadanie.getLacznaKwota()));
        return ZamowienieResponseDTO.from(zapisane);
    }

    @Transactional
    public ZamowienieResponseDTO zmienStatus(Long id, ZmianaStatusuRequestDTO zadanie) {
        Zamowienie zamowienie = znajdz(id);
        zamowienie.setStatus(zadanie.getStatus());
        return ZamowienieResponseDTO.from(zamowienie);
    }

    private Zamowienie znajdz(Long id) {
        return zamowienia.findById(id)
                .orElseThrow(() -> new ZamowienieNieZnalezioneException(id));
    }
}