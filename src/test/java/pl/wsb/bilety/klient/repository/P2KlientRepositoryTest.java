package pl.wsb.bilety.klient.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.bilety.klient.entity.Klient;
import java.math.BigDecimal;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2KlientRepositoryTest {

    @Autowired
    private KlientRepository repository;

    @Test
    @DisplayName("P2 Którzy klienci złożyli co najmniej jedno zamówienie o łącznej kwocie nie niższej niż podana? Każdy klient tylko raz.")
    void powinienZwrocicUnikalnychKlientowZMinimalnaKwota() {
        List<Klient> wynik = repository.znajdzKlientowZKwotaOd(new BigDecimal("89.00"));

        assertThat(wynik).hasSize(2);
        assertThat(wynik)
                .extracting(Klient::getImieNazwisko)
                .containsExactlyInAnyOrder("Anna Kowalska", "Jan Nowak");
    }
}