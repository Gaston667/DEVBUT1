#include <stdio.h>
#include <stdlib.h>


int main(int argc, char const *argv[])
{
	int entier;
	printf("Entrez un entier: ");
	scanf("%d", &entier);

	for (int ligne = 0; ligne < 2*entier +1; ++ligne)
	{
		for (int col = 0; col < 2*entier+1; ++col)
		{
			if ((ligne < 2*entier /2 )|| ligne > 2*entier /2 )
			{
				if (col < 2*entier /2 || col > 2*entier /2)
				{
					printf(" ");
				}else{
					printf("+");
				}
			}else{
				printf("+");
			}
		}
		printf("\n");
	}
	return 0;
}