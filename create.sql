DROP TABLE IF EXISTS lignes_commandes;
DROP TABLE IF EXISTS commandes;
DROP TABLE IF EXISTS clients;
DROP TABLE IF EXISTS produit;

CREATE TABLE clients (
        id_client SERIAL PRIMARY KEY,
        nom VARCHAR(80) NOT NULL,
        email VARCHAR(120) NOT NULL UNIQUE,
        ville VARCHAR(60) NOT NULL
);

CREATE TABLE commandes (
        id_commande SERIAL PRIMARY KEY,
        id_client INTEGER NOT NULL REFERENCES clients(id_client),
        date_heure TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
        statut INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE produit (
         id_produit SERIAL PRIMARY KEY,
         nom VARCHAR(80) NOT NULL,
         prix_unitaire NUMERIC(10,2) NOT NULL
); 

CREATE TABLE lignes_commandes (
        id_ligne SERIAL PRIMARY KEY,
        id_commande INTEGER NOT NULL REFERENCES commandes(id_commande) ON DELETE CASCADE,
        id_produit INTEGER NOT NULL REFERENCES produit(id_produit),
        quantite INTEGER NOT NULL CHECK (quantite > 0),
        prix NUMERIC(10,2) NOT NULL
);