package pl.wsb.bilety.zamowienie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.bilety.zamowienie.entity.PozycjaZamowienia;
import java.util.List;

public interface PozycjaZamowieniaRepository extends JpaRepository<PozycjaZamowienia, Long> {

    @Query("""
        select r.nazwa as nazwaRodzaju,
               count(p) as liczbaPozycji,
               sum(p.ilosc) as lacznaLiczbaSztuk
        from PozycjaZamowienia p join p.rodzajBiletu r
        group by r.nazwa
        order by sum(p.ilosc) desc
        """)
    List<StatystykaBiletow> znajdzNajlepiejSprzedajaceSieBilety();

    interface StatystykaBiletow {
        String getNazwaRodzaju();
        long getLiczbaPozycji();
        Long getLacznaLiczbaSztuk();
    }
}