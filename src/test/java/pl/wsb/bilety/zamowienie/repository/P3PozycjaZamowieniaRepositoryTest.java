package pl.wsb.bilety.zamowienie.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.bilety.zamowienie.repository.PozycjaZamowieniaRepository.StatystykaBiletow;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3PozycjaZamowieniaRepositoryTest {

    @Autowired
    private PozycjaZamowieniaRepository repository;

    @Test
    @DisplayName("P3 Które rodzaje biletów sprzedają się najlepiej? Wynik: nazwa rodzaju biletu, liczba pozycji zamówień, łączna liczba sprzedanych sztuk, od największej liczby sztuk.")
    void powinienZwrocicStatystykiSprzedazyBiletow() {
        List<StatystykaBiletow> wynik = repository.znajdzNajlepiejSprzedajaceSieBilety();

        assertThat(wynik).hasSize(2);

        assertThat(wynik.get(0).getNazwaRodzaju()).isEqualTo("Normalny");
        assertThat(wynik.get(0).getLiczbaPozycji()).isEqualTo(2L);
        assertThat(wynik.get(0).getLacznaLiczbaSztuk()).isEqualTo(3L);

        assertThat(wynik.get(1).getNazwaRodzaju()).isEqualTo("Ulgowy");
        assertThat(wynik.get(1).getLiczbaPozycji()).isEqualTo(2L);
        assertThat(wynik.get(1).getLacznaLiczbaSztuk()).isEqualTo(2L);
    }
}