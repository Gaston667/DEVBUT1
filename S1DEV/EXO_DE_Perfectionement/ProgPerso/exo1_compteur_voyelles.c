/*
	Exercice 1 : Compter les Voyelles et les Consonnes
	Objectif : Écrire un programme qui demande à l’utilisateur de saisir une chaîne de caractères, puis utilise une boucle pour parcourir cette chaîne et compter le nombre de voyelles et de consonnes.

	Points clés : Conditions, gestion des caractères et boucles.

	Conseils :

	Utilise une boucle for ou while pour parcourir chaque caractère.
	Utilise des conditions pour vérifier si chaque caractère est une voyelle (a, e, i, o, u) ou une consonne.
	Exemple de sortie :
		Entrez une chaîne : Programmation
			Voyelles : 5
			Consonnes : 8

*/
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>

#define TAILLE_MAX 100
#define VOYELLES "aeiouy"
#define CONSONNES "bcdfghjklmnpqrstvwxz"

int main(int argc, char const *argv[])
{
	int voyelles = 0; int consonne = 0;
	char* input = malloc(TAILLE_MAX * sizeof(char));
	// Verification du fonctionment de malloc 
	if (input == NULL)
	{
	 	perror("Échec de l'allocation mémoire");
    	exit(EXIT_FAILURE);
	}

	printf("Entrez une chaîne : ");
	fgets(input, 100, stdin);

	// Nous allons parcourir 
	for (int i = 0; input[i] != '\0'; ++i)
	{
		if (strchr(VOYELLES, tolower(input[i])))
		{
			voyelles ++;
		}else if (strchr(CONSONNES, tolower(input[i]))){
			consonne ++;
		}
	}	
	printf("Le texte est: %s\n", input);
	free(input);
	printf("Voyelles : %d\nConsonne : %d\n", voyelles, consonne);
	return 0;
}