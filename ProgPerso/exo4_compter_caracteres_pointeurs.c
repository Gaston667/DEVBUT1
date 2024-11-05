/*
Exercice 4 : Compter les Caractères dans une Chaîne avec des Pointeurs
Objectif : Écrire un programme qui compte le nombre de caractères dans une chaîne de caractères sans utiliser strlen.

Points clés : Gestion des caractères, pointeurs, boucles.

Conseils :

Utilise un pointeur pour parcourir la chaîne de caractères jusqu’au caractère nul \0.
Incrémente un compteur à chaque itération.

Exemple de sortie :
Entrez une chaîne : Bonjour
Nombre de caractères : 7
*/
#include <stdio.h>
#include <stdlib.h>


int main(int argc, char const *argv[])
{
	// Ce programe compte meme les espace
	char caracteres;
	int nbr_caracteres = 0;
	printf("Entrez une chaîne : ");
	while((caracteres = getchar())!= '\n'){

		//Cette condition permet de ne pas compter les espcaes
		if (caracteres != ' ')
		{
			nbr_caracteres++;
		}
	}
	printf("Nombre de caractères : %d\n", nbr_caracteres);
	return 0;
}