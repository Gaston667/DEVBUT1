#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

struct node{
	int data;
	struct node* next; 
};

// Cette fonction creer un neou
struct node* create_node(int data){
	struct node* res;
	struct node* new_node = malloc(sizeof(struct node));
	new_node -> data = data;
	new_node -> next = NULL;
	res = new_node;

	return res;
}

unsigned int longueur(struct node *head){
	struct node *comteur = head;
	unsigned short int res;
	while(comteur != NULL){
		comteur = comteur->next;
		res++;
	}
	return res;
}


void ajouteDebut(int data, struct node** head){
	/* Ici on a utiliser ** parce que on doit derefere deux fois car head est un ppoiteur de pointeur ;
	Du coup pour obtenir le contenue de my_liste qui est l'addresse du neod de tete
	(car my liste est un pointeur qui pointe vers le neod de tete) il faut faire *head */
	struct node* new_node = create_node(data);
	new_node->next = *head;
	*head = new_node;
}

void ajouteFin(int data, struct node** head){
	struct node* new_node = create_node(data);
	if(*head == NULL){
		*head = new_node;
		return;
	}
	struct node* lecteur = *head;
	while(lecteur -> next != NULL){
		lecteur = lecteur -> next;
	}
	lecteur->next = new_node;
}


void Affiche_liste(struct node* head){
	struct node* lecteur = head;
	printf("{ ");
	while(lecteur != NULL){
		// Pour ne pas avoir -> a la fin de laffcihage on fais ce code ci dessous;
		// sinon les if il ne servent a rien
		if (lecteur->next != NULL)
		{
			printf("%d -> ", lecteur->data);
			
		}else{
			printf("%d", lecteur->data);

		}
		lecteur = lecteur->next;
	}
	printf(" }\n");
}

//Cette fonction detruit le premier node(maillon) de la lite
int popDebut(struct node **head) {
    if (*head == NULL) {
        printf("Liste vide\n");
        return -1; // Retourner une valeur spéciale pour indiquer une erreur
    }

    struct node *temp = *head;
    int value = temp->data;  // Sauvegarder la valeur
    *head = temp->next;      // Avancer la tête de la liste
    free(temp);              // Libérer le nœud
    return value;            // Retourner la valeur
}





// Fonction pour retirer le plus grand élément d'une liste et retourner sa valeur
int popMax(struct node **head) {
    if (*head == NULL) {
        fprintf(stderr, "Liste vide\n");
        exit(EXIT_FAILURE);
    }

    struct node *current = *head;
    struct node *maxNode = current;
    struct node *prev = NULL;
    struct node *prevMax = NULL;

    while (current != NULL) {
        if (current->data > maxNode->data) {
            prevMax = prev;
            maxNode = current;
        }
        prev = current;
        current = current->next;
    }

    // Supprimer maxNode de la liste
    if (prevMax == NULL) {
        // Le nœud max est le premier élément
        *head = maxNode->next;
    } else {
        prevMax->next = maxNode->next;
    }

    int maxValue = maxNode->data;
    free(maxNode);
    return maxValue;
}


// Fonction pour trier une liste par sélection
void triParSelection(struct node **head) {
    struct node *sortedList = NULL;
    while (*head != NULL) {
        int maxValue = popMax(head); // Trouver et retirer le plus grand élément
        ajouteDebut(maxValue, &sortedList); // Ajouter cet élément au début de la liste triée
    }
    *head = sortedList; // La liste triée devient la nouvelle liste
}






int main(int argc, char const *argv[])
{
	// ma_liste est enfaite head dans les fonctions ci dessus.
	// on passe l'adresse &ma_lsite (qui est enfqite l'adresse du pointeur qui contient l'adresse du neod de tete)..>
	// <.. car on veut modifier ma_liste et aussi manipuler ...>
	// <... le next du nouveau neod qui va prendre le neod de tete
	// et le neod de tete(qui est ma_liste) vas prendre l'adresse de nouveau noed
	//struct node* multiple_3_7; 
	struct node* multiple_3_7 = NULL; 
	struct node* multiple_5_13 = NULL; 
	struct node* combinaison = NULL;
	
	//printf("La taille est: %hu\n", longueur(ma_liste)); 
	//Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	ajouteFin(1, &multiple_3_7);
	for (int i = 1; i < 50; ++i)
	{
		if (i%3 == 0 || i%7 == 0)
		{
			ajouteFin(i, &multiple_3_7);
		}
	}

	ajouteFin(1, &multiple_5_13);
	for (int i = 1; i < 50; ++i)
	{
		if (i%5 == 0 || i%13 == 0)
		{
			ajouteFin(i, &multiple_5_13);
		}
	}

	Affiche_liste(multiple_3_7);
	Affiche_liste(multiple_5_13);

	for (int i = 0; i < 22; ++i)
	{
		ajouteFin(popDebut(&multiple_3_7), &combinaison);
	}	
	for (int i = 0; i < 13; ++i)
	{
		ajouteFin(popDebut(&multiple_5_13), &combinaison);
	}
	
	//tri la liste
	triParSelection(&combinaison);

	Affiche_liste(combinaison);



	return 0;
}