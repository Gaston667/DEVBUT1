--Algassimou Pellel Diallo 

--TP:2

--Q1) Liste des buveur 

	SELECT * From BUVEUR

--Q2) Liste des BUVEUR (NUMBUVEUR, nom, Ville)

	SELECT NUMBUVEUR, NOM, Ville From BUVEUR;

--Q3) Liste des numéros et noms des buveurs habitant 'PARIS',

	SELECT NUMBUVEUR, NOM From BUVEUR
	WHERE VILLE = 'PARIS';

--Q4) Liste des buveurs (numéros et noms) qui habitent 'PARIS' et des buveurs qui habitent ‘MACON’

--Q5) Affichez les crus des vins de la région 'LOIRE' (sans la clause Distinct et avec la clause Distinct),
--Q6) Liste des différentes villes où habitent les buveurs
--Q7) Liste des numéros de commande où la quantité commandée est comprise entre 10 et 50 (avec la clause Between et sans la clause Between)
--Q8) Liste des numéros de commande livrées après le 1er décembre 1987
--Q9) Liste des vins (n° et cru) dont le cru commence par la lettre B
--Q10)Liste des viticulteurs (n° et nom) dont le nom contient 'LIN'
--Q11)Liste des buveurs (N°, nom) qui n’habitent ni PARIS, ni MACON (2 solutions dont une avec Not IN),
