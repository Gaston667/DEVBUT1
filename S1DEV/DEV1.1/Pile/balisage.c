#include <stdio.h>
#include <string.h>
#include <stdlib.h>

// Définition de la structure de la pile pour stocker les balises ouvrantes
struct node {
	char balise[20];// Une balise peut contenir jusqu'à 20 caractères
	struct node *suivant;// Pointeur vers l'élément suivant dans la pile
};

// Fonction pour empiler une balise dans la pile
void push(struct node **pile, const char *balise) {
	// Création d'un nouvel élément pour la pile
	struct node *nouveau = (struct node *)malloc(sizeof(struct node));
	// Copier la balise dans le nouvel élément
	strcpy(nouveau->balise, balise);
	// Ajouter cet élément au sommet de la pile
	nouveau->suivant = *pile;
	*pile = nouveau;
}

// Fonction pour désempiler une balise de la pile
char *pop(struct node **pile) {
	if (*pile == NULL){
		return NULL; // Si la pile est vide, retourner NULL	
	} 
	struct node *temp = *pile;// Stocker l'élément à retirer
	char *balise = malloc(strlen(temp->balise)+1);// allouer de la memoire pour la copy
	strcpy(balise, temp->balise);// copy la balise dans la memoire allouer
	*pile = (*pile)->suivant;// Mettre à jour le sommet de la pile
	free(temp);// Libérer la mémoire de l'ancien sommet
	return balise;// Retourner la balise retirée
}

// Fonction pour réinitialiser un tableau de caractères à zéro
void reinitialiser_tableau(char *tableau, size_t taille) {
	// Mettre chaque caractère du tableau à '\0'
	for (size_t i = 0; i < taille; i++) {
		tableau[i] = '\0';
	}
}

void affche_liste(struct node *pile){
	struct node * lecteur = pile;
	while(lecteur != NULL){
		printf("|%s|\n",lecteur->balise);
		lecteur = lecteur->suivant;
	}
}

// Fonction principale pour vérifier les balises HTML
void verifier_html() {
	// Ouvrir le fichier HTML en lecture
	FILE *flux = fopen("test.html", "r");
	if (flux == NULL) {
		printf("Erreur lors de l'ouverture du fichier.\n");
		return;
	}

	struct node *la_pile = NULL; // Pile pour stocker les balises ouvrantes
	char data;  // Variable pour stocker un caractère lu
	char balise[20];  // Tableau pour stocker une balise
	int index;  // Index pour remplir le tableau `balise`

	// Lire le fichier caractère par caractère
	while (fread(&data, sizeof(char), 1, flux) == 1) {
		// Si un caractère '<' est trouvé, commencer à lire une balise
		if (data == '<') {
			index = 0; // Réinitialiser l'index
			reinitialiser_tableau(balise, sizeof(balise)); // Réinitialiser le tableau `balise`
		

			// Lire la balise jusqu'à trouver le caractère '>'
			do {
			fread(&data, sizeof(char), 1, flux);
			if (data != '>') {// Si ce n'est pas '>', ajouter le caractère à la balise
				balise[index++] = data;
			}
			} while (data != '>' && index < 20); // Arrêter si on atteint '>' ou la taille maximale

			// Vérification de la balise
			if (balise[0] == '/') {
				// Si la balise commence par '/', c'est une balise fermante
				char *derniere = pop(&la_pile); // Récupérer la dernière balise ouvrante de la pile
				if (derniere == NULL || strcmp(derniere, balise + 1) != 0) {
					// Si la pile est vide ou la balise ne correspond pas, signaler une erreur
					printf("Erreur : balise fermante </%s> ne correspond pas à une balise ouvrante <%s>.\n",balise + 1, derniere);
					fclose(flux);
					return;
				}
			} else {
				// Sinon, c'est une balise ouvrante : l'ajouter à la pile
				push(&la_pile, balise);

			}
		}
	}

	// Vérifier si toutes les balises sont fermées
	if (la_pile != NULL) {
		// Si la pile contient encore des balises, signaler une erreur
		printf("Erreur : certaines balises ouvrantes ne sont pas fermées.\n");
		while (la_pile != NULL) {
			printf("Balise non fermée : <%s>\n", pop(&la_pile));
		}
	} else {
		// Si la pile est vide, toutes les balises sont correctement fermées
		printf("Toutes les balises sont correctement fermées.\n");
	}

	
	affche_liste(la_pile);


	// Fermer le fichier
	fclose(flux);
}

int main() {
	// Appeler la fonction pour vérifier le fichier HTML
	verifier_html();

	return 0;
}
 