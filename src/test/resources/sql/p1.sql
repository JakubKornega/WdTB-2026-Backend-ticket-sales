INSERT INTO wydarzenie (id, nazwa, miejsce, data_wydarzenia, pojemnosc, status)
VALUES (9001, 'Testowy Koncert P1', 'Wrocław', '2026-12-15 19:00:00', 5000, 'PLANOWANE');

INSERT INTO rodzaj_biletu (id, nazwa, cena, ilosc_dostepna, poczatek_sprzedazy, aktywny, wydarzenie_id)
VALUES (9001, 'VIP', 350.00, 50, '2026-10-01', true, 9001),
       (9002, 'Ulgowy', 80.00, 200, '2026-10-01', true, 9001),
       (9003, 'Normalny', 150.00, 500, '2026-10-01', true, 9001);