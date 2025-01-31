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

unsigned short int longueur(struct node *head){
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

void insertAtPosition(int data, struct node ** head, int position){
	if (position < 0){
		printf("Position Invalide.\n");
	}
	if(position == 0){ // si la position est egale a 0
		ajouteDebut(data, head);
		return;
	}
	// creation du node
	struct node * new_node = create_node(data);
	struct node * lecteur = *head;
	int lecteur_Position = 0;
	while(lecteur != NULL && lecteur_Position < position - 1){
		lecteur = lecteur -> next;
		lecteur_Position++;
	}
	if (lecteur == NULL){
		printf("Position Invalide.\n");
		free(new_node);
		return;
	}

	new_node->next = lecteur->next;
	lecteur->next =new_node;

	
	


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


//Cette fonction detruit le dernier node(maillon) de la lite
int popFin(struct node **head) {
    if (*head == NULL) {
        printf("Liste vide\n");
        return -1; // Retourner une valeur spéciale pour indiquer une erreur
    }

    if ((*head)->next == NULL) {
        // Si la liste contient un seul nœud
        int value = (*head)->data;
        free(*head);
        *head = NULL;
        return value;
    }

    struct node *current = *head;
    while (current->next->next != NULL) {
        current = current->next; // Aller jusqu'au penultième nœud
    }

    int value = current->next->data; // Sauvegarder la valeur du dernier nœud
    free(current->next);             // Libérer le dernier nœud
    current->next = NULL;            // Déconnecter le dernier nœud
    return value;                    // Retourner la valeur
}


void popAtPosition(struct node ** head, int position){
	if (position < 0 || *head == NULL){
		printf("Position Invalide.\n");
	}
	if(position == 0){ // si la position est egale a 0
		popDebut(head);
		return;
	}
	// creation du lesteur
	struct node * lecteur = *head;
	int lecteur_Position = 0;
	while(lecteur != NULL && lecteur_Position < position - 1){
		lecteur = lecteur -> next;
		lecteur_Position++;
	}
	if (lecteur == NULL){
		printf("Position Invalide.\n");
		return;
	}

	struct node* ex_node = lecteur->next;
	lecteur->next = lecteur->next->next;
	free(ex_node);
}


void popValue(struct node ** head, int datasup){
	if(*head == NULL){
		printf("La liste est vide.");
		return;
	}

	struct node * lecteur = *head;
	struct node * precedent = NULL;

	while(lecteur != NULL && lecteur -> data != datasup){
		precedent = lecteur;
		lecteur = lecteur -> next;
	}

	if (lecteur == NULL)
	{
		printf("Valeur non trouver dans la liste\n");
		return;
	}


	//si le noed a sup c'est le premier noed
	if (precedent == NULL){
		*head = lecteur->next;
	}else{
		precedent->next = lecteur->next; // qui relie les noed a droite et a gauche de ce que je veux sup
	}

	free(lecteur);
}

bool rechercher_elment(struct node * head, int value){ // sur l'utilisation de bool faut inclure stdbool.h
	if(head == NULL){
		printf("La liste est vide.");
		return false;
	}

	struct node * lecteur = head;
	while(lecteur != NULL && lecteur->data != value){
		lecteur = lecteur->next;
	}

	if (lecteur == NULL)
	{
		return false;
	}else{
		return true;
	}


}

void insert_apres(struct node ** head, int Vcible, int data){
	if (*head == NULL)
	{
		printf("La liste est vide");
		return;
	}

	struct node *  new_node = create_node(data);

	struct node * lecteur = *head;
	while(lecteur != NULL && lecteur->data != Vcible){
		lecteur = lecteur->next;
	}

	if (lecteur == NULL)
	{
		printf("Valeur non trouver dans la liste\n");
		return;
	}

	new_node->next = lecteur->next;
	lecteur->next = new_node;


}

// Permutation circulaire dans le sens direct
void rotationDirecte(struct node **head) {
    if (*head == NULL || (*head)->next == NULL) {
        return;
    }

    int lastValue = popFin(head);
    ajouteDebut(lastValue, head);
}

// Permutation circulaire dans le sens inverse
void rotationInverse(struct node **head) {
    if (*head == NULL || (*head)->next == NULL) {
        return;
    }

    int firstValue = popDebut(head);
    ajouteFin(firstValue, head);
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

// Fonction pour créer une liste circulaire à partir d'une liste chaînée
void creerListeCirculaire(struct node **head) {
    if (*head == NULL) {
        return; // Liste vide
    }

    struct node *current = *head;

    // Parcourir jusqu'au dernier nœud
    while (current->next != NULL) {
        current = current->next;
    }

    // Relier le dernier nœud au premier pour créer une boucle
    current->next = *head;
}

// Fonction pour afficher une liste circulaire (avec un arrêt après un cycle complet)
void afficheCirculaire(struct node *head) {
    if (head == NULL) {
        printf("Liste vide\n");
        return;
    }

    struct node *current = head;
    do {
        printf("%d -> ", current->data);
        current = current->next;
    } while (current != head);
    printf("(boucle)\n");
}


int main(int argc, char const *argv[])
{
	// ma_liste est enfaite head dans les fonctions ci dessus.
	// on passe l'adresse &ma_lsite (qui est enfqite l'adresse du pointeur qui contient l'adresse du neod de tete)..>
	// <.. car on veut modifier ma_liste et aussi manipuler ...>
	// <... le next du nouveau neod qui va prendre le neod de tete
	// et le neod de tete(qui est ma_liste) vas prendre l'adresse de nouveau noed
	struct node* ma_liste; 
	ajouteDebut(3, &ma_liste); 
	ajouteDebut(2, &ma_liste); 
	ajouteFin(4, &ma_liste);
	ajouteDebut(1, &ma_liste); 
	ajouteFin(5, &ma_liste); 
	ajouteFin(6, &ma_liste);
	ajouteFin(7, &ma_liste);
	ajouteDebut(0, &ma_liste); 
	printf("La taille est: %hu\n", longueur(ma_liste)); 
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	popDebut(&ma_liste);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	popDebut(&ma_liste);
	popDebut(&ma_liste);
	popDebut(&ma_liste);	
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	popFin(&ma_liste);
	popFin(&ma_liste);
	popFin(&ma_liste);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	ajouteFin(6, &ma_liste);
	ajouteFin(7, &ma_liste);
	ajouteFin(8, &ma_liste);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	insertAtPosition(5,&ma_liste,1);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	popAtPosition(&ma_liste, 3);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	popValue(&ma_liste,6);
	Affiche_liste(ma_liste);// on le donne juste l'addresse du noed de tete 
	if(rechercher_elment(ma_liste, 6)){
		printf("pour le 6 oui\n");
	}else{
		printf("pour le 6 non\n");
	}
	if(rechercher_elment(ma_liste, 8)){
		printf("pour le 8 oui\n");
	}else{
		printf("pour le 8 non\n");
	}
	insert_apres(&ma_liste, 5, 6);
	Affiche_liste(ma_liste);
	insert_apres(&ma_liste, 6, 7);
	Affiche_liste(ma_liste);
	insert_apres(&ma_liste, 9, 10);

	for (int i = 0; i < 1; i++) {
        rotationDirecte(&ma_liste);
    }
    printf("Liste après rotationDirect :\n");
	Affiche_liste(ma_liste);

    for (int i = 0; i < 2; i++) {
        rotationInverse(&ma_liste);
    }
    printf("Liste après rotationInverse :\n");
	Affiche_liste(ma_liste);
	
	insert_apres(&ma_liste, 5, 10);
	Affiche_liste(ma_liste);

   	triParSelection(&ma_liste);
	Affiche_liste(ma_liste);

	creerListeCirculaire(&ma_liste);
	afficheCirculaire(ma_liste);




	return 0;
}