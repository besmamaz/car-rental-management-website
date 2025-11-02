INSERT INTO catalogue (id, nom) VALUES
(1, 'Catalogue Premium'),
(2, 'Catalogue Électrique');

INSERT INTO voiture (id, marque, modele, prix, description, image_url, catalogue_id) VALUES
(1, 'BMW', 'Series 3', 35000, 'Luxury sedan', '/images/bmw.jpg', 1),
(2, 'Audi', 'A4', 32000, 'Premium sedan', '/images/audi.jpg', 1);
INSERT INTO voiture (id, marque, modele, prix, description, image_url, catalogue_id) VALUES
(3, 'Tesla', 'Model 3', 45000, 'Electric sedan with cutting-edge technology', '/images/tesla.jpg', 2);

INSERT INTO options (id, name) VALUES
(1, 'Bluetooth'),
(2, 'Sunroof');
INSERT INTO options (id, name) VALUES
(3, 'Autopilot'),
(4, 'Long Range Battery');

INSERT INTO voiture_option (voiture_id, option_id) VALUES
(1, 1), (1, 2), (2, 1);
INSERT INTO voiture_option (voiture_id, option_id) VALUES
(3, 3), 
(3, 4);



INSERT INTO commandes (acompte, date_commande, prix_total, status_commande, user_id, voiture_id)
VALUES 
    (2500.00, '2024-12-26 11:20:00', 35000.00, 'EN_ATTENTE', 4, 204),
    (1800.00, '2024-12-26 13:15:00', 25000.00, 'EN_ATTENTE', 5, 205),
    (4000.00, '2024-12-26 15:30:00', 55000.00, 'EN_ATTENTE', 6, 206);




    INSERT INTO details_commande (commune, date_livraison, tel, wilaya, commande_id)
VALUES 
    ('Oran Centre', '2024-12-29 10:00:00', '0555234567', 'Oran', 2),
    ('Constantine Centre', '2024-12-30 11:30:00', '0555345678', 'Constantine', 3),
    ('Annaba Ville', '2024-12-31 09:15:00', '0555456789', 'Annaba', 4);




    INSERT INTO paiement (cvv, date_expiration_carte, num_carte_bancaire, commande_id)
VALUES 
    ('567', '2025-09-30', '4567890123456789', 5),
    ('890', '2026-04-30', '5678901234567890', 6),
    ('345', '2025-11-30', '4789012345678901', 7);


    