package pl.wsb.bilety.bilet.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.bilety.bilet.entity.RodzajBiletu;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1RodzajBiletuRepositoryTest {

    @Autowired
    private RodzajBiletuRepository repository;

    @Test
    @DisplayName("P1 Jakie rodzaje biletów oferujemy na wydarzenie o podanej nazwie? Od najtańszego.")
    void powinienZwrocicBiletyNaWydarzenieOdNajtanszego() {
        List<RodzajBiletu> wynik = repository.findByWydarzenie_NazwaOrderByCenaAsc("Koncert Rockowy");

        assertThat(wynik).hasSize(2);
        assertThat(wynik.get(0).getNazwa()).isEqualTo("Ulgowy");
        assertThat(wynik.get(1).getNazwa()).isEqualTo("Normalny");
    }
}