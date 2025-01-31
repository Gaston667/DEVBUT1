#include <stdio.h>

int main(int argc, char const *argv[])
{	
	//Exercice3
	//1.
	int n = 0;
	int base = 1;
	printf("Entrez un reel: ");
	scanf("%d", &n);
	/*for (int i = 0; i < n; ++i)
	{	
		if (i == 0)
		{
			printf(" 2 puissance (0) = 1 \n");
		}if (i == 1)
		{
			printf(" 2 puissance (1) = 2 \n");
		}if(i>1){
			base = base + base;
			printf(" 2 puissance (%d) = %d \n", i, base);
		}
	}*/

	//corriger 
	int i = 0;
	while(base < n){
		printf("2 puissance (%d) = %d\n", i, base);
        base *= 2; // Double la base pour obtenir la prochaine puissance de 2
        i++;
	}

	
	return 0;
}