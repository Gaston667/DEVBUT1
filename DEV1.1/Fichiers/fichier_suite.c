#include <stdio.h>
#include <stdlib.h>


void compteur(){
	FILE* flux;
	int nombre_execution = 0;
	flux = fopen("nbfois.o", "r");
	fread(&nombre_execution,sizeof(int),1,flux);
	fclose(flux);
	nombre_execution++;
	printf("%d\n", nombre_execution);
	flux = fopen("nbfois.o", "w");
	fwrite(&nombre_execution,sizeof(int),1,flux);
	fclose(flux);
}

void hexadecimal(char const *argv2[]){
	FILE* flux;
	int Ligne;
	int chifre-hexa;
	flux = fopen(argv2[0] "r");
	fread(&chifre-hexa,sizeof(int),1,flux);
	while(!feof(flux)){
		printf("%s\n", );
	}
	fclose(flux);
}

int main(int argc, char const *argv[])
{

	//compteur: Écrivez un programme qui affiche le nombre de fois qu'il a été exécuté.
	compteur();	

	//Hexadécimal.
	hexadecimal(argv[1]);
	return 0;
}