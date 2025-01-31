/*
Exercice 3 : Inverser un Tableau d’Entiers
Objectif : Écrire un programme qui inverse les éléments d’un tableau d’entiers sans utiliser de tableau supplémentaire.

Points clés : Boucles, tableaux, pointeurs.

Conseils :

Utilise des pointeurs pour permuter les éléments du début et de la fin du tableau.
Une boucle for peut être utilisée pour échanger les éléments jusqu’à atteindre le milieu du tableau.
Exemple de sortie :
Tableau avant inversion : 1 2 3 4 5
Tableau après inversion : 5 4 3 2 1
*/

#include <stdlib.h>
#include <stdio.h>

int main(int argc, char const *argv[])
{
	int tableau[5] = {1, 2, 3, 4, 5};

	// Afficher le tableau avant invesion 
	for (int i = 0; i < 5; ++i)
	{
		printf("%d ", tableau[i]);
	}

	printf("\n");

	// methode 1
	/*
	for (int i = 0, j = 5 - 1; i < j; ++i, --j)
	{
		// echanger les elements
		int temp = tableau[i];
		tableau[i] = tableau[j];
		tableau[j] = temp;
	}
	*/

	// Methode 2
	for (int i = 0; i < 3; ++i)
	{
		// echanger les elements
		int temp = tableau[i];
		tableau[i] = tableau[4 - i];
		tableau[4 - i] = temp;
	}

	// Afficher la sortie apres inversion
	for (int i = 0; i < 5; ++i)
	{
		printf("%d ", tableau[i]);
	}
	printf("\n");

	return 0;
}