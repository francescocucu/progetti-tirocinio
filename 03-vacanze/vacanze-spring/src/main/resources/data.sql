-- data.sql: dati di prova.
-- Spring lo esegue da solo a ogni avvio, DOPO che Hibernate ha creato le tabelle
-- (grazie a spring.jpa.defer-datasource-initialization=true).
-- H2 è in memoria: i dati spariscono quando fermo l'app, e qui vengono reinseriti.

-- STRUTTURE: 3 località, 2 strutture ciascuna
INSERT INTO strutture (nome, localita, tipo, fascia, servizi) VALUES
  ('Skeever Ammiccante', 'Solitude', 'locanda',   4, 'taverna, bardo, camere'),           -- id 1
  ('Collegio dei Bardi', 'Solitude', 'accademia', 5, 'biblioteca, lezioni, camere'),      -- id 2
  ('Giumenta Pezzata',   'Whiterun', 'locanda',   3, 'taverna, bardo, camere'),           -- id 3
  ('Cacciatore Ubriaco', 'Whiterun', 'negozio',   2, 'armeria, bancone'),                 -- id 4
  ('Bee and Barb',       'Riften',   'locanda',   3, 'taverna, camere'),                  -- id 5
  ('Ragged Flagon',      'Riften',   'taverna',   1, 'bancone, gilda dei ladri');         -- id 6

-- APPARTAMENTI: l'ultimo numero è id_struttura (la FK)
INSERT INTO appartamenti (numero, piano, tipo, metri_quadri, servizi, prezzo, id_struttura) VALUES
  ('SK-1',  1, 'doppia',          18, 'colazione inclusa',  45.00, 1),
  ('SK-2',  1, 'suite',           30, 'mezza pensione',     80.00, 1),
  ('CB-01', 0, 'singola',         12, 'pensione completa',  60.00, 2),
  ('CB-02', 2, 'suite',           40, 'pensione completa', 150.00, 2),
  ('GP-1',  1, 'doppia',          20, 'colazione inclusa',  40.00, 3),
  ('GP-2',  1, 'singola',         10, 'nessuno',            25.00, 3),
  ('BB-1',  1, 'doppia',          16, 'colazione inclusa',  35.00, 5),
  ('RF-0',  0, 'singola',          8, 'nessuno',            15.00, 6);
