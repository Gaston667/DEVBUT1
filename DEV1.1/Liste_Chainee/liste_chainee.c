#include <stdio.h>
#include <stdlib.h>
#include <time.h>

struct maillon{
	unsigned short int valeur;
	struct maillon* suivant;
};

typedef struct maillon mail;
typedef struct maillon* list;

list creationListe(){
	list res;
	//Creation de la liste (premier maillon)
	srand(time(NULL));
	list liste = malloc(sizeof(list));
	liste -> valeur = rand()%888+111;
	liste -> suivant = NULL;

	// Creation des autres maillon
	for (int i = 0; i < 9; ++i)
	{
		list constructeur = malloc(sizeof(list));
		constructeur -> valeur = rand()%888+111;
		constructeur -> suivant = liste;

		liste = constructeur;
	}
		
	res = liste;
	return res;
}


void afficheliste(mail* premier_mail){
	mail* lecteur;
	printf("[ ");
	for (lecteur = premier_mail; lecteur != NULL; lecteur =  lecteur -> suivant)
	{
		
		printf("%hu ", lecteur -> valeur);
		

	}
	printf("]\n");
}

unsigned short int minmaxliste(mail* premier_mail){
	mail* lecteur;
	unsigned short int res = 0;
	for (lecteur = premier_mail; lecteur != NULL; lecteur =  lecteur -> suivant)
	{
		if (lecteur -> valeur > res)
		{
			res = lecteur -> valeur;
		}
		
	}
	return res;
}




void destroy(mail* premier_mail){

}


int main(int argc, char const *argv[])
{
	list l = creationListe();
	//liste Maliste = &nouveau_mail ;
	afficheliste(l);
	printf("Max = %hu\n", minmaxliste(l));
	return 0;
}