#include <stdio.h>
#include <stdlib.h>


void challenger(int newScore, const char newjoueur[4]){
	FILE * flux = fopen("top10", "r+");
	int scoreJoureur;
	char *nom = calloc(sizeof(char), 3);


	fread(&scoreJoureur, sizeof(int), 1, flux);
	fread(nom, sizeof(char), 3, flux);
	//Chercher l'endroit ou placer le nouveau score et placer 
	while(!feof(flux)){
		if (newScore <= scoreJoureur)
		{
			fread(&scoreJoureur, sizeof(int), 1, flux);
			fread(nom, sizeof(char), 3, flux);

		}else{
			fwrite(&newScore, sizeof(int), 1, flux);
			fwrite(newjoueur, sizeof(char), 3, flux);
			fread(&scoreJoureur, sizeof(int), 1, flux);
			fread(nom, sizeof(char), 3, flux);
			fclose(flux);
			break;
		}
	}

}

int main(int argc, char const *argv[])
{
	// Challenger
	challenger(strtol(argv[1], NULL, 10), argv[2]);
	return 0;
	return 0;
}