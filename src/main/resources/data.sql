INSERT INTO AUTEUR (nom, prenom) VALUES
('Hugo', 'Victor'),
('De Saint-Exupéry', 'Antoine'),
('Camus', 'Albert'),
('Maruyama', 'Kugame');

INSERT INTO DOCUMENT (dtype, titre, annee, auteur_id, disponible, nb_pages) VALUES
('Livre', 'Les Misérables', 1862, 1, TRUE, 1344),
('Livre','Notre-Dame de Paris', 1831, 1 , TRUE, 960),
('Livre','Le Petit Prince', 1943, 2, FALSE, 66 ),
('Livre','L étranger', 1942, 3, TRUE, 159);

INSERT INTO DOCUMENT (dtype, titre, annee, auteur_id, disponible, duree_minutes) VALUES
('Film', 'Overlord & Sacred Kingdom', 2025, 4, TRUE, 138 );
