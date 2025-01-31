#include <stdio.h>
#include <stdlib.h>
#include <time.h>
int main(int argc, char const *argv[])
{	// 1.Devinette
	/*	int n;
		int i = 0;
		srand(time(NULL));
		int nbr_myst = (rand() % 100);
		printf("Veuillez entrez un entier: ");
		scanf("%d", &n);
		while(i < 4){
			//printf("%d\n", n);		
			if(n == nbr_myst){
				printf("BRAVO tu as trouve le nombre mystere \n");
				break;
			}if(n < nbr_myst){
				printf("Veuillez entrez un entier plus grand: ");
				scanf("%d", &n);
			}if(n > nbr_myst){
				printf("Veuillez entrez un entier plus petit: ");
				scanf("%d", &n);	
			}
			i++;
		}printf("Tu n'as pas de chance haha.\nLe nombre mystere est: %d\n", nbr_myst);
	*/
	//Primarité
	/*	int n; 
		printf("Veuillez entrez un entier naturel: "); 
		scanf("%d", &n); 
		int b = 1;
		for (int i = 2; i < n; ++i)
		{
			if (n<i){printf("Cet entier n'est premier \n");} 
			b =b && (n%i!=0);
		}
		if(b == 1){
			printf("Cet entier est premier \n");
		}else{
			printf("Cet entier n'est pas premier\n");
		}
	*/
	//Table de mutiplication
		int n; 
		printf("Veuillez entrez un entier naturel: "); 
		scanf("%d", &n); 
		for (int ligne = 0; ligne <= n; ++ligne)
		{	
			printf("\n");
			for(int colonne = 0; colonne <= n; ++colonne){
				if(colonne != )
				printf("   %3d", ligne * colonne);
			}
		}
		printf("\n");

	return 0;
}