#include <stdio.h>
#include <stdlib.h>
#include <time.h>

void triangle(int hauteur){
	for (int i = 0; i < hauteur; ++i)
	{
		for (int k = 0; k < hauteur; ++k)
		{
			if(k <= i){
				printf("*");
			}else{
				printf(" ");
			}
		}
		printf("\n");
	}
}

void carre(int hauteur){
	for (int i = 0; i < hauteur; ++i)
	{
		for (int j = 0; j < hauteur; ++j)
		{	
			if (hauteur-1 == j || i == hauteur-1 )
			{
				printf("*");
			}else if (j == 0 || i == 0)
			{
				printf("*");
			}
			else{
				printf(" ");
			}
		}
		printf("\n");
	}
}
void menu(){
	int hauteur = 0;
	char type;
	while(type != 'q'){
		printf("-------------------\n");
		printf("t) Triangle\n");
		printf("c) Carre\n");
		printf("q) quitter\n");
		printf("Votre choix ? --> ");
		scanf("%c",&type);	

		if (type == 't')
		{
			printf("Hauteur: ");
			scanf("%d",&hauteur);
			triangle(hauteur);
		}

		if (type == 'c')
		{
			printf("Hauteur: ");
			scanf("%d",&hauteur);
			carre(hauteur);
		}
		getchar();
	}
	
	printf("Au revoir...\n");
}

void remplir_tableau_random(int tab[]){
	srand(time(NULL));
	for (int i = 0; i < 10; ++i)
	{
		tab[i] = rand()%50 - 50;
	}
}

void affichage_tableau(int tab[]){
	for (int i = 0; i < 10; ++i)
	{	
		printf("+");
		for (int i = 0; i < 5; ++i)
		{
			printf("-");
		}
	}
	printf("+\n");
	printf("|");
	for (int i = 0; i < 10; ++i)
	{
		printf("%4d |", tab[i]);
	}
	printf("\n");
	for (int i = 0; i < 10; ++i)
	{	
		printf("+");
		for (int i = 0; i < 5; ++i)
		{
			printf("-");
		}
	}
	printf("+\n");
}

void invesion_tableau(int tab[]){
	int temp = 0;
	for (int i = 0; i < 5; ++i)
	{
		temp = tab[i];
		tab[i] = tab[9-i];
		tab[9-i] = temp;
	}
}

// La fonction je l'ai juste creer pour mieux structuré mon code 
void mirror(){
	int tab[10];
	remplir_tableau_random(tab);
	affichage_tableau(tab);
	invesion_tableau(tab);
	affichage_tableau(tab);
}

int zero(double a) {
  a = 0.0;
  return a;
}
// La fonction qui geère l'exo sur 0
void gere0(){
	double x=37.5;
	printf("avant : %f\n", x);
  	//zero(x);
  	x = zero(x);
  	printf("apres : %f\n", x);
}
// Échange

void swap(int* Pa, int* Pb){
	
}

int main(int argc, char const *argv[])
{
	// Découpage.  
		//menu();
	// Mirror.
		//mirror();
	// Zero.
		//gere0();
		/*
			ça ne fonctionne pas, car le programme  change ne que le paramètre a c'est a dire la variable local a dans la fonction zero.
			Et donc quand on fais zero(x) la variable a est = à 35.5 puis elle passe à 0.0 
			et comme on n'affecte pas cet valeur à x, x ne change pas. 
			Pour corriger  on doit faire:
			
			int zero(double a){
  				a = 0.0;
  				return a
  			}
  			et puis dans gere0 on fair: 
  			x = zero(x)			
		*/

	// 

	return 0;
}