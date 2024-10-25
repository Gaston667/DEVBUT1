#include <stdio.h>

int main(int argc, char const *argv[])
{	
	// Exercice 1
	char c;
	printf("Entrez un caractere: ");
	c = getchar();
	if (c < 48)
	{
		printf("ce caractere est un symbole \n");
	}
	if (c >= 58 && c< 65 || c > 90 && c <96 || c >= 123 && c < 128)
	{
		printf("ce caractere est un symbole \n");
	}
	if (c >= 48 && c < 58)
	{
		printf("ce caractere est un chiffre \n");
	}
	if(c >= 65 && c < 91){
		printf("ce caractere est une lettre majuscule\n");
	}
	if(c >= 97 && c < 123){
		printf("ce caractere est une lettre minuscule\n");
	}

	return 0;
}