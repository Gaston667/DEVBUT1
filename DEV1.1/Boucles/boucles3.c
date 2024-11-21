#include <stdio.h>
#include <stdlib.h>

int main(int argc, char const *argv[])
{/*
	//1. Sapin													
	// ----
	// ----
	// ----
	int hauteur = 0;
	printf("Hauteur: ");
	scanf("%d",&hauteur);

	for (int ligne = 0; ligne < hauteur; ++ligne)
	{
		// Première partie 
		for (int col = 0; col < hauteur; ++col)
		{
			if (hauteur-ligne < col+1)
			{
				printf("*");
			}else{
				printf("");
			}
		}

		// Seconde partie
		for (int col = 0; col < hauteur; ++col)
		{
			if (ligne >= col)
			{
				printf("*");
			}else{
				printf(" ");
			}
		}
		
		printf("\n");
	}
*/
	


	
	int hauteur = 0;
	char type;
	while(type != 'q'){
		printf("-------------------\nt) Triangle\n");
		printf("c) Carre\n");
		printf("q) quitter\n");
		printf("Votre choix ? --> ");
		scanf("%c",&type);	
		
		//hauteur*2;

		if (type == 't')
		{
			printf("Hauteur: ");
			scanf("%d",&hauteur);
			for (int i = 0; i < hauteur; ++i)
			{
				for (int j = 0; j < hauteur; ++j)
				{	
					if(hauteur-i <= j+1)
					{
						printf("*");
					}else{
						printf("-");
					}
					
				}

				for (int k = 0; k < hauteur; ++k)
				{
					if(k < i){
						printf("*");
					}else{
						printf("-");
					}
				}
				printf("\n");
			}
		}
		
		if (type == 'c')
		{
			printf("Hauteur: ");
			scanf("%d",&hauteur);
			for (int i = 0; i < hauteur; ++i)
			{
				for (int j = 0; j < hauteur; ++j)
				{	
					printf("*");
				}
				printf("\n");
			}

		}
		getchar();
	}
	printf("Au revoir...\n");
	
	return 0;
}	

