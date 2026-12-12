package pl.wsb.bilety.bilet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bilety.bilet.entity.RodzajBiletu;
import java.util.List;

public interface RodzajBiletuRepository extends JpaRepository<RodzajBiletu, Long> {

    List<RodzajBiletu> findByWydarzenie_NazwaOrderByCenaAsc(String nazwa);
}