-- 5a: inserire nuove musei
INSERT INTO musei (nome, citta, tipo, fascia, servizi)
VALUES ('MOMA', 'Roma', 'Arte Contemporanea', 4, 'installazioni, mostre '),
       ('Louvre', 'Parigi', 'Arte storica', 4, 'quadri, reperti, manufatti (ridateci la Gioconda)'),
       ('MuseoCarino', 'Frascati', 'Oggetti carini', 5, 'Tutte cose' );

-- 5b: musei di una citta
SELECT * FROM musei
WHERE citta = 'Frascati';

-- 5c: musei di una citta e di una fascia
SELECT * FROM musei
WHERE citta = 'Frascati' AND fascia = 5;

-- 6a: inserire opere di una museo
INSERT INTO opere (titolo, anno, autore, tecnica, valore, id_museo)
VALUES ('Oggetto carino nr 33', 1969, 'Giorgione', 'lavorazione di pongo', 9999999, 3);
