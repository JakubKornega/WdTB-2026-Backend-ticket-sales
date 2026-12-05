package pl.wsb.bilety.klient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.bilety.klient.entity.Klient;
import java.math.BigDecimal;
import java.util.List;

public interface KlientRepository extends JpaRepository<Klient, Long> {

    @Query("""
        select distinct k
        from Zamowienie z join z.klient k
        where z.lacznaKwota >= :minKwota
        """)
    List<Klient> znajdzKlientowZKwotaOd(@Param("minKwota") BigDecimal minKwota);
}