#include <stdio.h>
#include <stdlib.h>

void records(){
	FILE* flux = fopen("top10", "r");

	int scoreJoureur;
	char nom[4];

	nom[3] = '\0';

	fread(&scoreJoureur, sizeof(int), 1, flux);
	fread(nom, sizeof(char), 3, flux);
	while(!feof(flux)){
		printf("00%d %s\n", scoreJoureur, nom);
		fread(&scoreJoureur, sizeof(int), 1, flux);
		fread(nom, sizeof(char), 3, flux);
	}

	fclose(flux);
}

void challenger(int newScore, const char newjoueur[4]){
	FILE * flux = fopen("top10", "r+");
	int scoreJoureur;
	char *nom = calloc(sizeof(char), 3);


	fread(&scoreJoureur, sizeof(int), 1, flux);
	fread(nom, sizeof(char), 3, flux);
	//Chercher l'endroit ou placer le nouveau score 
	while(!feof(flux)){
		if (newScore <= scoreJoureur)
		{
			printf("00%d %s\n", scoreJoureur, nom);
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
	// Records
	records();

	// Challenger
	challenger(strtol(argv[1], NULL, 10), argv[2]);
	return 0;
}