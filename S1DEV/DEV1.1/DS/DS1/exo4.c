#include <stdio.h>
#include <stdlib.h>
#include <time.h>
int main(int argc, char const *argv[])
{	// 1.
	    char n;
		int r = 0;
		srand(time(NULL));
		int nbr_myst = (rand() % 2);
		printf("Pile (p) ou Face (f): ");
		scanf("%c", &n);
		getchar();
		while(n != 's'){
		if (nbr_myst == 0 && n == 'p' || nbr_myst == 1 && n == 'f' )
		{
			printf("gagner\n");
			r++;
		}else
		{
			printf("perdu\n");
		}
		srand(time(NULL));
		nbr_myst = (rand() % 2);

		printf("Pile (p) ou Face (f): ");
		scanf("%c", &n);
		getchar();
		}
		printf("vous avez gagner %d fois\n", r);


	return 0;
}