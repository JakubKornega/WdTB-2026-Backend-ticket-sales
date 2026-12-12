package pl.wsb.bilety.wydarzenie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bilety.wydarzenie.entity.Wydarzenie;

public interface WydarzenieRepository extends JpaRepository<Wydarzenie, Long> {
}