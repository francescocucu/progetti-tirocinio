-- 5a: inserire nuove strutture
INSERT INTO strutture (nome, localita, tipo, fascia, servizi)
VALUES ('Locanda di Riverwood', 'Riverwood', 'locanda', 2, 'taverna, camere'),
       ('Dragonsreach', 'Whiterun', 'palazzo', 5, 'sala del trono, camere');

-- 5b: strutture di una località
SELECT * FROM strutture
WHERE localita = 'Whiterun';

-- 5c: strutture di una località e di una fascia
SELECT * FROM strutture
WHERE localita = 'Solitude' AND fascia = 5;

-- 6a: inserire appartamenti di una struttura
INSERT INTO appartamenti (numero, piano, tipo, metri_quadri, servizi, prezzo, id_struttura)
VALUES ('AS-03', 0, 'camera', 8, 'sputacchiera', 15.5, 6);

-- 6b: tipologie distinte degli appartamenti di una struttura
SELECT DISTINCT a.tipo
FROM appartamenti a
JOIN strutture s ON a.id_struttura = s.id
WHERE s.nome = 'Collegio dei Bardi';

-- 6c: appartamenti di una località e di una tipologia
SELECT s.nome, a.prezzo, a.metri_quadri, a.servizi
FROM appartamenti a
JOIN strutture s ON a.id_struttura = s.id
WHERE s.localita = 'Whiterun' AND a.tipo = 'doppia';

-- 6d: strutture di una località con almeno un appartamento entro la soglia di prezzo
SELECT DISTINCT s.nome
FROM strutture s
JOIN appartamenti a ON a.id_struttura = s.id
WHERE s.localita = 'Riften' AND a.prezzo <= 30;

-- 6e: strutture di una località con fascia pari o superiore
SELECT nome, fascia FROM strutture
WHERE localita = 'Solitude' AND fascia >= 4;