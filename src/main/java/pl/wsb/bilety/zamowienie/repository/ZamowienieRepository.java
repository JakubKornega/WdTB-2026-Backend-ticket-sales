package pl.wsb.bilety.zamowienie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bilety.zamowienie.entity.Zamowienie;
import java.util.List;

public interface ZamowienieRepository extends JpaRepository<Zamowienie, Long> {

    List<Zamowienie> findByStatusIgnoreCase(String status);
}