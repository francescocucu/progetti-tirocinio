INSERT INTO menu (id, nome, giorno) VALUES
  (1, 'Classico',  'Lunedì'),
  (2, 'Vegano',    'Lunedì'),
  (3, 'Bambini',   'Lunedì'),
  (4, 'Classico',  'Martedì'),
  (5, 'Vegano',    'Martedì'),
  (6, 'Classico',  'Mercoledì'),
  (7, 'Pesce',     'Mercoledì'),
  (8, 'Classico',  'Giovedì'),
  (9, 'Classico',  'Venerdì'),
  (10, 'Pesce',    'Venerdì'),
  (11, 'Degustazione', 'Sabato'),
  (12, 'Pranzo della domenica', 'Domenica');
  
  INSERT INTO vini (id, colore, nome, anno, produttore) VALUES
  (1, 'Rosso',     'Chianti Classico',        2021, 'Cantina Poggio Alto'),
  (2, 'Rosso',     'Barolo',                  2018, 'Tenuta Le Langhe'),
  (3, 'Rosso',     'Montepulciano d''Abruzzo', 2022, 'Vigneti del Gran Sasso'),
  (4, 'Bianco',    'Vermentino di Sardegna',  2023, 'Cantina Costa Smeralda'),
  (5, 'Bianco',    'Falanghina',              2023, 'Tenuta Campi Flegrei'),
  (6, 'Bianco',    'Soave Classico',          2022, 'Cantina Colli Veronesi'),
  (7, 'Rosato',    'Cerasuolo d''Abruzzo',    2023, 'Vigneti del Gran Sasso'),
  (8, 'Bollicine', 'Prosecco Superiore',      2023, 'Cantina Valdobbiadene'),
  (9, 'Dolce',     'Moscato d''Asti',         2023, 'Tenuta Le Langhe');

INSERT INTO portate (tipo) VALUES
  ('Antipasto'),   -- id 1
  ('Primo'),       -- id 2
  ('Secondo'),     -- id 3
  ('Contorno'),    -- id 4
  ('Dolce');       -- id 5
  
  INSERT INTO piatti (nome, prezzo, id_portata) VALUES
  -- Antipasti (portata 1)
  ('Bruschetta al pomodoro',        6.00, 1),   -- id 1
  ('Tagliere di salumi e formaggi', 12.00, 1),  -- id 2
  ('Insalata di mare',              11.00, 1),  -- id 3

  -- Primi (portata 2)
  ('Spaghetti alla carbonara',      12.00, 2),  -- id 4
  ('Penne all''arrabbiata',         10.00, 2),  -- id 5
  ('Spaghetti alle vongole',        15.00, 2),  -- id 6
  ('Risotto ai funghi porcini',     14.00, 2),  -- id 7

  -- Secondi (portata 3)
  ('Tagliata di manzo',             18.50, 3),  -- id 8
  ('Cotoletta alla milanese',       16.00, 3),  -- id 9
  ('Orata al forno',                17.00, 3),  -- id 10
  ('Polpette di ceci',              12.00, 3),  -- id 11

  -- Contorni (portata 4)
  ('Patate al forno',               4.50, 4),   -- id 12
  ('Verdure grigliate',             5.00, 4),   -- id 13

  -- Dolci (portata 5)
  ('Tiramisù',                      6.00, 5),   -- id 14
  ('Panna cotta',                   5.50, 5),   -- id 15
  ('Sorbetto al limone',            4.50, 5);   -- id 16
  
  INSERT INTO ingredienti (nome) VALUES
  -- Base e condimenti
  ('Olio extravergine d''oliva'),   -- id 1
  ('Aglio'),                        -- id 2
  ('Cipolla'),                      -- id 3
  ('Peperoncino'),                  -- id 4
  ('Pepe nero'),                    -- id 5
  ('Zucchero'),                     -- id 6
  ('Burro'),                        -- id 7

  -- Erbe e agrumi
  ('Basilico'),                     -- id 8
  ('Prezzemolo'),                   -- id 9
  ('Rosmarino'),                    -- id 10
  ('Limone'),                       -- id 11

  -- Pasta, riso, pane
  ('Spaghetti'),                    -- id 12
  ('Penne'),                        -- id 13
  ('Riso Carnaroli'),               -- id 14
  ('Pane'),                         -- id 15
  ('Pangrattato'),                  -- id 16
  ('Savoiardi'),                    -- id 17

  -- Verdure e legumi
  ('Pomodoro'),                     -- id 18
  ('Funghi porcini'),               -- id 19
  ('Rucola'),                       -- id 20
  ('Patate'),                       -- id 21
  ('Zucchine'),                     -- id 22
  ('Melanzane'),                    -- id 23
  ('Peperoni'),                     -- id 24
  ('Ceci'),                         -- id 25

  -- Carne e salumi
  ('Guanciale'),                    -- id 26
  ('Manzo'),                        -- id 27
  ('Vitello'),                      -- id 28
  ('Prosciutto crudo'),             -- id 29
  ('Salame'),                       -- id 30

  -- Pesce
  ('Polpo'),                        -- id 31
  ('Gamberi'),                      -- id 32
  ('Cozze'),                        -- id 33
  ('Vongole'),                      -- id 34
  ('Orata'),                        -- id 35

  -- Latticini e uova
  ('Uova'),                         -- id 36
  ('Pecorino romano'),              -- id 37
  ('Parmigiano Reggiano'),          -- id 38
  ('Mascarpone'),                   -- id 39
  ('Panna'),                        -- id 40

  -- Altro
  ('Caffè'),                        -- id 41
  ('Cacao');                        -- id 42
  
  INSERT INTO piatti_ingredienti (id_piatto, id_ingrediente) VALUES
  -- 1. Bruschetta al pomodoro: pane, pomodoro, aglio, olio, basilico
  (1, 15), (1, 18), (1, 2), (1, 1), (1, 8),

  -- 2. Tagliere di salumi e formaggi: prosciutto, salame, pecorino, parmigiano
  (2, 29), (2, 30), (2, 37), (2, 38),

  -- 3. Insalata di mare: polpo, gamberi, cozze, limone, prezzemolo, olio
  (3, 31), (3, 32), (3, 33), (3, 11), (3, 9), (3, 1),

  -- 4. Spaghetti alla carbonara: spaghetti, guanciale, uova, pecorino, pepe
  (4, 12), (4, 26), (4, 36), (4, 37), (4, 5),

  -- 5. Penne all'arrabbiata: penne, pomodoro, aglio, peperoncino, olio
  (5, 13), (5, 18), (5, 2), (5, 4), (5, 1),

  -- 6. Spaghetti alle vongole: spaghetti, vongole, aglio, prezzemolo, olio
  (6, 12), (6, 34), (6, 2), (6, 9), (6, 1),

  -- 7. Risotto ai funghi porcini: riso, porcini, burro, parmigiano, cipolla
  (7, 14), (7, 19), (7, 7), (7, 38), (7, 3),

  -- 8. Tagliata di manzo: manzo, rucola, olio
  (8, 27), (8, 20), (8, 1),

  -- 9. Cotoletta alla milanese: vitello, uova, pangrattato, burro
  (9, 28), (9, 36), (9, 16), (9, 7),

  -- 10. Orata al forno: orata, limone, prezzemolo, olio
  (10, 35), (10, 11), (10, 9), (10, 1),

  -- 11. Polpette di ceci: ceci, pangrattato, prezzemolo, aglio, olio
  (11, 25), (11, 16), (11, 9), (11, 2), (11, 1),

  -- 12. Patate al forno: patate, rosmarino, olio
  (12, 21), (12, 10), (12, 1),

  -- 13. Verdure grigliate: zucchine, melanzane, peperoni, olio
  (13, 22), (13, 23), (13, 24), (13, 1),

  -- 14. Tiramisù: savoiardi, mascarpone, uova, caffè, cacao, zucchero
  (14, 17), (14, 39), (14, 36), (14, 41), (14, 42), (14, 6),

  -- 15. Panna cotta: panna, zucchero
  (15, 40), (15, 6),

  -- 16. Sorbetto al limone: limone, zucchero
  (16, 11), (16, 6);
  
  INSERT INTO menu_piatti (id_menu, id_piatto) VALUES
  -- 1. Lunedì – Classico: tagliere, carbonara, tagliata, patate, tiramisù
  (1, 2), (1, 4), (1, 8), (1, 12), (1, 14),

  -- 2. Lunedì – Vegano: bruschetta, arrabbiata, polpette di ceci, verdure, sorbetto
  (2, 1), (2, 5), (2, 11), (2, 13), (2, 16),

  -- 3. Lunedì – Bambini: carbonara, cotoletta, patate, panna cotta
  (3, 4), (3, 9), (3, 12), (3, 15),

  -- 4. Martedì – Classico: bruschetta, risotto, cotoletta, verdure, tiramisù
  (4, 1), (4, 7), (4, 9), (4, 13), (4, 14),

  -- 5. Martedì – Vegano: bruschetta, arrabbiata, polpette di ceci, patate, sorbetto
  (5, 1), (5, 5), (5, 11), (5, 12), (5, 16),

  -- 6. Mercoledì – Classico: tagliere, carbonara, tagliata, verdure, panna cotta
  (6, 2), (6, 4), (6, 8), (6, 13), (6, 15),

  -- 7. Mercoledì – Pesce: insalata di mare, vongole, orata, verdure, sorbetto
  (7, 3), (7, 6), (7, 10), (7, 13), (7, 16),

  -- 8. Giovedì – Classico: bruschetta, risotto, tagliata, patate, tiramisù
  (8, 1), (8, 7), (8, 8), (8, 12), (8, 14),

  -- 9. Venerdì – Classico: tagliere, arrabbiata, cotoletta, patate, panna cotta
  (9, 2), (9, 5), (9, 9), (9, 12), (9, 15),

  -- 10. Venerdì – Pesce: insalata di mare, vongole, orata, patate, tiramisù
  (10, 3), (10, 6), (10, 10), (10, 12), (10, 14),

  -- 11. Sabato – Degustazione: tagliere, insalata di mare, carbonara, risotto, tagliata, orata, tiramisù
  (11, 2), (11, 3), (11, 4), (11, 7), (11, 8), (11, 10), (11, 14),

  -- 12. Domenica – Pranzo della domenica: tagliere, carbonara, tagliata, patate, verdure, tiramisù
  (12, 2), (12, 4), (12, 8), (12, 12), (12, 13), (12, 14);
  
  INSERT INTO menu_vini (id_menu, id_vino) VALUES
  (1, 1), (1, 4),            -- Lun Classico: Chianti, Vermentino
  (2, 5),                    -- Lun Vegano: Falanghina
                             -- Lun Bambini: nessun vino!
  (4, 3), (4, 6),            -- Mar Classico: Montepulciano, Soave
  (5, 7),                    -- Mar Vegano: Cerasuolo
  (6, 1), (6, 5),            -- Mer Classico: Chianti, Falanghina
  (7, 6), (7, 8),            -- Mer Pesce: Soave, Prosecco
  (8, 2), (8, 4),            -- Gio Classico: Barolo, Vermentino
  (9, 3), (9, 5),            -- Ven Classico: Montepulciano, Falanghina
  (10, 4), (10, 8),          -- Ven Pesce: Vermentino, Prosecco
  (11, 2), (11, 6), (11, 8), (11, 9),  -- Sab Degustazione: Barolo, Soave, Prosecco, Moscato
  (12, 1), (12, 9);          -- Dom: Chianti, Moscato
  
  
  
