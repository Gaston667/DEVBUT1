--Algassimou Pellel Dialloa

--TP:3 --> Requêtes avec Jointures


--Q1) Liste des buveurs (N°, nom et ville) qui ont passé au moins une commande (avec Distinct et sans Distinct, en SQL89 et SQL92),
 
 		--SQL92: 
 			Select Distinct numbuveur , nom, ville From BUVEUR Natural join COMMANDE;
 			Select numbuveur , nom, ville From BUVEUR Natural join COMMANDE;
 		--SQL89: 
 			Select Distinct b.numbuveur, nom ville From Buveur b, COMMANDE c Where c.NUMBUVEUR = b.NUMBUVEUR
 			Select b.numbuveur, nom ville From Buveur b, COMMANDE c Where c.NUMBUVEUR = b.NUMBUVEUR



--Q2) Liste des viticulteurs (N°, nom et ville) qui proposent du vin de 'LOIRE' de millésime 1983 (SQL89 et SQL92)
		--SQL89: 
			Select v.numvitic, nom, ville 
			From VITICULTEUR viti, VIN V 
			Where V.NUMVITIC = viti.NUMVITIC 
			AND REGION = 'LOIRE' 
			AND MILLESIME = '1983';
		--SQL92: 
			Select numvitic, nom, ville 
			From VITICULTEUR Natural join VIN
			Where REGION = 'LOIRE' 
			AND MILLESIME = '1983';Select v.numvitic, nom, ville 
			From VITICULTEUR viti, VIN V 
			Where V.NUMVITIC = viti.NUMVITIC 
			AND REGION = 'LOIRE' 
			AND MILLESIME = '1983';

--Q3)  Liste des buveurs (N°, nom) qui ont commandé du vin de cru 'POMMARD' (SQL89 et SQL92)
		--SQL89: 
			Select B.numbuveur, nom  
			From Buveur B, Commande Co, Vin V
			WHERE B.NUMBUVEUR = Co.NUMBUVEUR AND Co.NUMVIN = V.NUMVIN AND CRU = 'POMMARD';

		--SQL92: 
			Select numbuveur, nom  
			From Buveur  Natural join COMMANDE NATURAL JOIN Vin 
			WHERE CRU = 'POMMARD';


--Q4)  Nom des viticulteurs à qui le buveur 1600 a commandé du vin (2 solutions : avec ou sans sous-requêtes)
		--SQL92:
			Select nom  
			From (VITICULTEUR v  Natural join VIN NATURAL JOIN COMMANDE) 
			WHERE NUMBUVEUR = 1600;
		--SQL89
			Select Vi.nom  
			From VITICULTEUR Vi, VIN V, COMMANDE C
			WHERE Vi.NUMVITIC = V.NUMVITIC  AND C.NUMVIN = V.NUMVIN AND C.NUMBUVEUR = 1600;

			-- Seconde methode 
				select nom
				from viticulteur 
				Where NUMVITIC in (select numvitic from vin
									WHERE NUMVIN in (Select NUMVIN from Commande 
														WHERE numbuveur = 1600));

	
--Q5)  Nom des viticulteurs à qui le buveur DUPOND a commandé du vin (SQL89 et SQL92)
		--SQL89: 
			Select V.nom  
			From VITICULTEUR V, VIN, Commande Co,BUVEUR B
			WHERE V.NUMVITIC = VIN.NUMVITIC AND VIN.NUMVIN = Co.NUMVIN AND Co.NUMBUVEUR = B.NUMBUVEUR AND B.nom = 'DUPOND';

--> Commande à revoir --SQL92:
			Select nom  
			From ( BUVEUR B Natural join Commande Natural join VIN) natural join  VITICULTEUR using(numvitic)
			WHERE B.nom = 'DUPOND';


--Q6) Liste des viticulteurs (N°, nom et ville) qui habitent la même ville que l'un de leur client (SQL89, SQL92)
--Q7) Les buveurs qui habitent dans la même ville que le buveur 1400 (traiter les 2 cas selon qu’ on souhaite avoir dans le résultat le buveur 1400)
--Q8) Les commandes qui spécifient une quantité du vin 140 inférieure à celle que spécifie
--Q9) la commande 11 pour ce même vin 
--Q10) Liste des vins avec le numéro des buveurs qui les ont éventuellement commandés (avec ou sans jointures externes).
--Q11) Les vins pour lesquels il n’y a pas de commande (au moins 2 solutions dont une avec jointure externe)



 
 



