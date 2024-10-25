#include<stdio.h>
#include<stdlib.h>
#include<time.h>

int main(int argc, char const *argv[])
{
	//Jeudi 17 octobre 2024
	// Remplissage
		/*
		int tab[10];
		srand(time(NULL));
		for (int i = 0; i < 10; ++i)
		{
			tab[i] = rand()%50 - 50;
			 
		}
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
		*/

	
	//Maximum 
	/*int tab[10];
		srand(time(NULL));
		int max = 0;
		int indexmax = 0;

		// Initialisation du tableau 
		for (int i = 0; i < 10; ++i)
		{
			tab[i] = rand()%100 - 50;
		}

		// Trouvons le plus grand 
		for (int i = 0; i < 10; ++i)
		{
			if (max < tab[i])
			{
				max = tab[i];
				indexmax = i;
			}
		}
		// Affichage de la flêche au dessus de la case de valeur Max
			// Affichage du tiret vertical
			for (int i = 0; i < 10; ++i)
			{
				if (i != indexmax)
				{
					printf("      ");
				}else{
					printf("   |");
				}
				
			}
			printf("\n");

			// Affichage du v
			for (int i = 0; i < 10; ++i)
			{
				if (i != indexmax)
				{
					printf("      ");
				}else{
					printf("   v");
				}
				
			}
			printf("\n");

		// Afficher le haut 
			for (int i = 0; i < 10; ++i)
			{	
				printf("+");
				for (int i = 0; i < 5; ++i)
				{
					printf("-");
				}
			}
			printf("+\n");

		// affiche le millieu 
			printf("|");
			for (int i = 0; i < 10; ++i)
			{
				printf("%4d |", tab[i]);
			}
			printf("\n");

		//affiche le bas
			for (int i = 0; i < 10; ++i)
			{	
				printf("+");
				for (int i = 0; i < 5; ++i)
				{
					printf("-");
				}
			}
			printf("+\n");*/


    // Recherche 
	    /*
	    int tab[10];
	    int n = 0;
	    int indice = -1;
		srand(time(NULL));
		for (int i = 0; i < 10; ++i)
		{
			tab[i] = rand()%100 - 50;
			 
		}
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
		printf("Entrez une valeur : ");
		scanf("%d", &n);
		for (int i = 0; i < 10; ++i)
		{
			if ( n == tab[i])
			{
				indice = i;
				break;
			}
		}
		printf("%d\n", indice);
		*/

	//Miroir
		int tab[10];
		int temp = 0;
		srand(time(NULL));
		for (int i = 0; i < 10; ++i)
		{
			tab[i] = rand()%50 - 50;
		}
		// Affichage avant inversion 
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
		// Inversion 
			for (int i = 0; i < 5; ++i)
			{
				temp = tab[i];
				tab[i] = tab[9-i];
				tab[9-i] = temp;
			}

		// Affichage aprés inversion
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

	return 0;
}