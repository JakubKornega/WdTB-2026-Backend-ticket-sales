INSERT INTO klient (id, imie_nazwisko, email, telefon, miasto, data_rejestracji, user_account_id)
VALUES (9001, 'Marek Testowy', 'marek.p2@test.pl', '500111222', 'Wrocław', '2026-09-01', NULL),
       (9002, 'Ewa Testowa', 'ewa.p2@test.pl', '500333444', 'Poznań', '2026-09-02', NULL);

INSERT INTO zamowienie (id, klient_id, data_zamowienia, status, laczna_kwota)
VALUES (9001, 9001, '2026-11-10 12:00:00', 'OPLACONE', 500.00),
       (9002, 9001, '2026-11-11 14:00:00', 'OPLACONE', 600.00),
       (9003, 9002, '2026-11-12 16:00:00', 'NOWE', 100.00);