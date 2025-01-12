#include <stdio.h>
#include <stdlib.h>
#include <string.h>


// Exercice 1 : Définir une structure simple

struct Etudiant{
	char nom[10];
	int age;
	float note;	
};


void afficheinfo(struct Etudiant p){
	printf("Nom: %s\nAge: %d ans\nNote: %.2f/20\n", p.nom, p.age, p.note);
}


int main(int argc, char const *argv[])
{

	//Exercice 2 : Saisir et afficher des données
	//Exercice 3 : Tableau de structures
	struct Etudiant Etudiants[3];
	
	for (int i = 0; i < 3; ++i)
	{
		struct Etudiant p;

		printf("Entrez l'etudiant nurmero %d \n", i+1);
		printf("Entrez le nom: ");
		scanf("%s", &p.nom);
		printf("Entrez l'age: ");
		scanf("%d", &p.age);
		printf("Entrez la note: ");
		scanf("%f", &p.note);
		printf("\n");

		Etudiants[i] = p;
	}

	//Affichage du tableau

	printf("Affichage\n");
	for (int i = 0; i < 3; ++i)
	{
		printf("Etudiant %d\n", i+1);
		afficheinfo(Etudiants[i]);
		printf("\n");
	}


	//Recherche
	printf("Recherche\n");
	char in[10];
	int found = 0;

	printf("Entrez le nom a rechercher: ");
	scanf("%s", &in);

	for (int e = 0; e < 3; ++e)
	{
		if(strcmp(Etudiants[e].nom, in) == 0){ //comparaison de nom
			printf("\nResultat: \n");
			afficheinfo(Etudiants[e]);
			printf("\n");
			found = 1;
			break;
		}
	}


	if (!found)
	{
		printf("Cet Etudiant n'est pas present dans la base de donne\n");
	}
	
	


	return 0;
}
