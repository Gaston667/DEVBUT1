#include <stdio.h>

int main(int argc, char const *argv[])
{
	/*
	// 1.Séquence
		int nbrs1 = 0;
		int nbrs2 = 0;
		printf("Entrez deux entier:\n");
		scanf("%d", &nbrs1);
		scanf("%d", &nbrs2);
		if (nbrs1 < nbrs2){
			printf("Voici dans l'ordre croissant tous les entiers compris entre %d et %d ces deux valeurs. \n", nbrs1, nbrs2);
			for(int i = nbrs1; i <= nbrs2; i++){
				printf("%d\n", i);
			}
		}
		if (nbrs1 > nbrs2){
			printf("Voici dans l'ordre croissant tous les entiers compris entre %d et %d ces deux valeurs .\n", nbrs2, nbrs1);
			for(int i = nbrs2; i <= nbrs1; i++){
				printf("%d\n", i);
			}
		}
		if (nbrs1 == nbrs2){
			printf("Les deux entiers que vous avez entre sont egaux.\n");
		}
	*/
	/*
	// 3.Table
		int nbr = 0;
		printf("Entrez un entier:\n");
		scanf("%d", &nbr);
		printf("Voici la table de multiplication de %d de 1 à 10 .\n\n", nbr);
		int res = 0;
		for(int i = 0; i <= 10; i++){
			res = nbr * i;
			printf("%8d   x%3d   =%5d\n", nbr, i, res);
		}
	*/
	/*
	// 4.Division
		int dividande = 0;
		int diviseur = 0;
		// le quotient c'est le nombre d'iteration de la boucle while qui décremente le dividande par le diviseur
		int quotient = 0;
		int reste = 0;
		printf("Entrez une valeur >= 0 : ");
		scanf("%d", &dividande);
		printf("Entrez une valeur > 0 : ");
		scanf("%d", &diviseur);
		reste = dividande;
		while(reste >= diviseur){
			reste -= diviseur;
			//printf("%d >= %d \n", dividande, diviseur);
			quotient++;
		}
		printf("--> %d = %d x %d + %d\n", dividande, diviseur, quotient, reste);
		*/

	
	return 0;
}