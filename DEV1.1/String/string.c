#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>


int main(int argc, char const *argv[])
{
	// 1. Lecture 

	/*char input[27];
	char mdp[27] = "ayoub";
	int  i = 0;
	printf("Taper un mot de passe (ne faisant pas plus de 26 caracteres) \n ---> ");
	char caractere = getchar();
	while( caractere != '\n' && i < 26){
		input[i] = caractere;
		i++;
		caractere = getchar();
	}
	
	//  On place le caractère de fin de string 
	if (i <= 26 )
	{
		input[i] = '\0';
	}

	// on effectue la compraison 
	if(strcmp(input, mdp) == 0){
		printf("Authentification a reussi.\n");
	}else{
		printf("Authentification non reussi.\n");
	}*/

	// 2. Statistique 
	char input[200];
	int nbrE = 0;
	int nbrChar = 0 ;
	printf("Taper un texte (ne ne depassant pas 200 caracteres) \n ---> ");
	fgets(input, 200, stdin);
	
	
	//  On parcoure le texte et on compare les char avec e si égalité alors e++
	for (int i = 0; i < 200; ++i)
	{
		if (strchr("Ee",(input[i])))
		{
			nbrE++;
		}

		for (int e = 0; e < i; ++i)
		{
			if(tolower(input[i]) != tolower(input[e])){
		 		nbrChar++;
		 		break;
			}
		} 
	}

	printf("le nombre de 'e' est: %d\n");
	printf("le nombre de caracteres diffrents : %d\n");
	

	return 0;
}
