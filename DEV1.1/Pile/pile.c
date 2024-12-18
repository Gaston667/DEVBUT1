#include <stdio.h>
#include <stdlib.h>
/*
// Definir une case de ma pile
struct maillon{
	char valeur;
	struct maillon* M_suivant;
	
};
//puff flemme
typedef struct maillon maillon;

//Definir ma pile 
typedef struct maillon* pile;

int empty (pile *maillon_sommet){
	return maillon_sommet==NULL;
}

void push(pile *pil, char newVal){
	pile nouveau_maillon = malloc(sizeof(maillon));
	nouveau_maillon-> valeur = newVal;
	nouveau_maillon-> M_suivant = *pil;
	*pil = nouveau_maillon;
}

// Retire et renvoie une valeur dans la pile 
char pop(pile maillon_sommet){ 
	int valeur = maillon_sommet->valeur;
	maillon *miallon_precedent = maillon_sommet;// La case de la pile qui contient la valeur precédente 
	maillon_sommet = maillon_sommet -> M_suivant;
	free(miallon_precedent); // On supprime cette case 
	return valeur;
}
/*
void affichePILE(pile * premier_mail){
	maillon** lecteur;
	for (lecteur = premier_mail; lecteur != NULL; lecteur =  lecteur->M_suivant)
	{
		
		printf("[%c]\n", lecteur -> valeur);
		

	}
}


int main(int argc, char const *argv[])
{
	pile p = NULL;

	printf("La pile attend vos ordres:\n> ");
	char input = getchar();
	char valeur;

	while(input != 'q'){
		if (input == '+'){
			valeur = getchar();
			push(&p, valeur);
			printf("Charactere %c a ete ajoute\n", valeur);
		}
		if (input == '-'){
			if (empty(p)){
				printf("La pile est vide!\n");
			}else{
				valeur = pop(p);
				printf("Charactere %c a ete supprime\n", valeur);
			}
		}
		getchar();
		printf("> ");
		input = getchar();
	}
	return 0;
}*/

// Definir une case de ma pile
struct Case{
	char valeur;
	struct maillon* suivant;
};

typedef struct maillon* pile;

int empty (pile *p){
	return p==NULL;
}

void push(pile **p, char v){
	
}

int main(int argc, char const *argv[])
{
	
	return 0;
}