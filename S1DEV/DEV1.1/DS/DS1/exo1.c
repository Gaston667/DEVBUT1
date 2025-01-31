/*#include <stdio.h>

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
}*/


// correction 

#include <stdio.h>

int main() {
    char c;

    // Demander un caractère à l'utilisateur
    printf("Entrez un caractere: ");
    c = getchar();  // Lire un caractère de l'entrée standard

    // Vérification si c'est une lettre minuscule
    if (c >= 'a' && c <= 'z') {
        printf("Ce caractere est une lettre minuscule\n");
    }
    // Vérification si c'est une lettre majuscule
    else if (c >= 'A' && c <= 'Z') {
        printf("Ce caractere est une lettre majuscule\n");
    }
    // Vérification si c'est un chiffre
    else if (c >= '0' && c <= '9') {
        printf("Ce caractere est un chiffre\n");
    }
    // Si ce n'est ni une lettre ni un chiffre, c'est un autre caractère
    else {
        printf("Ce caractere est un autre symbole ou caractère spécial\n");
    }

    return 0;
}
