#include<stdio.h>
#include<stdlib.h>
#include<time.h>

int main(int argc, char const *argv[])
{
	//1.Cartographie
	/*
		float flo;
		double doub;
		long double longdoub;
		char charac;
		short int shint;
		int entier;
		unsigned long int unlongint;
		printf("adresses du float: %p\n adresses du double: %p\nadresses du long double: %p\nadresses du char: %p\nadresses du short int: %p\nadresses du int: %p\nadresses du unsigned long int: %p\n", &flo, &doub, &longdoub, &charac, &shint, &entier, &unlongint);
	*/

	//Alphabet
	/*
		char min, maj;
		char *p = NULL;

		for (min = 'a', maj = 'A'; maj <= 'Z'; min++, maj++)
		{
			p = (p == &min) ? &maj : &min;
			putchar(*p);
		}
		
		// Ce code affiche les lettres de l'alphabet en alternant les miniscule et les majuscule: aBcD....Z
	*/

	//Mort Vivant
	/*
		int *p;

		if(time(NULL)%2){
			int x = 59;
			p = &x;
			//printf("%d\n", x);
		}else{
			int y = 31;
			p = &y;
			printf("%d\n", y);
		}
		
		printf("%d\n", *p);
	*/

	//Conversion 
		long int n = 4614256656552045848L;
		double* p = (double*) &n;
		// on roujoute cette ligne pour multiplier les bit de pi par 
		// 2 mais en utilisant le type double pas le type Long int 
		double tow_p = *p * 2;

		printf("pi = %f\n", *p);
		printf("2pi = %f\n", tow_p);

	//

	return 0;
}
