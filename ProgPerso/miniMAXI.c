/*
Exercice 2 : Plus Grand de Trois Nombres
Objectif : Écrire un programme qui prend trois nombres en entrée et affiche le plus grand des trois.

Étapes :

Demande à l'utilisateur de saisir trois nombres entiers.
Utilise des conditions if pour comparer les trois nombres.
Affiche le plus grand des trois nombres.
Exemple de sortie :
Entrez trois nombres : 4 9 6
Le plus grand nombre est : 9

*/

//Code 

#include <stdio.h>
#include <stdlib.h>


int main(int argc, char const *argv[])
{	
	// initialisation des variables 
	int tableau[3] = {0};
	int max;

    // Demander à l'utilisateur de saisir trois nombres
    printf("Entrez trois nombres : ");
    scanf("%d %d %d", &tableau[0], &tableau[1], &tableau[2]);

    // Afficher les nombres saisis (pour vérifier)
    printf("Vous avez saisi : %d, %d et %d\n", tableau[0], tableau[1], tableau[2]);
	
	for (int i = 0; i < 3; ++i)
	{
		if (tableau[i] > max)
		{
			max = tableau[i];
		}
	}

	printf("Le plus grand nombre est : %d\n", max);
	return 0;
}