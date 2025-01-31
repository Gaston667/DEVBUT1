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

void hexdump(const char *filename) {
    FILE *file = fopen(filename, "r");
    if (!file) {
        perror("Erreur lors de l'ouverture du fichier");
        exit(EXIT_FAILURE);
    }

    unsigned char buffer[16]; // Tampon pour lire 16 octets à la fois
    size_t bytesRead;
    unsigned long offset = 0; // Offset pour chaque ligne

    while ((bytesRead = fread(buffer, 1, sizeof(buffer), file)) > 0) {
        // Afficher l'offset en hexadécimal
        printf("%08lx  ", offset);

        // Afficher les octets en hexadécimal
        for (size_t i = 0; i < 16; i++) {
            if (i < bytesRead) {
                printf("%02x ", buffer[i]);
            } else {
                printf("   "); // Remplir avec des espaces si moins de 16 octets lus
            }

            if (i == 7) {
                printf(" "); // Ajouter un espace supplémentaire au milieu
            }
        }

        // Afficher les caractères ASCII correspondants
        printf(" |");
        for (size_t i = 0; i < bytesRead; i++) {
            if (buffer[i] >= 32 && buffer[i] <= 126) {
                printf("%c", buffer[i]); // Caractère imprimable
            } else {
                printf("."); // Remplacer les caractères non imprimables par un point
            }
        }
        printf("|\n");

        offset += 16;
    }

    fclose(file);
}


int main(int argc, char const *argv[])
{

	//compteur: Écrivez un programme qui affiche le nombre de fois qu'il a été exécuté.
	compteur();	

	//Hexadécimal.
	if (argc != 2) {
        fprintf(stderr, "Usage: %s <filename>\n", argv[0]);
        return 0;
    }
	hexdump(argv[1]);
	return 0;
}