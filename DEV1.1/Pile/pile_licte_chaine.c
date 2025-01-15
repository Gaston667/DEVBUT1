#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Definir une case de ma pile
struct node{
	char data;
	struct node* next;
	
};

struct node* creatnode(char data){
	struct node * new_node = malloc(sizeof(struct node));
	new_node -> data = data;
	new_node -> next = NULL;
}


int empty (struct node * head){
	return head==NULL;
}

void push(struct node ** head, char data){
	// Creation du nouveau maillon	
	struct node * new_node = creatnode(data);
	new_node -> next = *head;
	*head = new_node;

}

// Retire et renvoie une valeur dans la pile 
char pop(struct node ** head){ 
	int data = (*head)->data;
	struct node * node_precedent = *head;// La case de la pile qui contient la valeur precédente 
	*head = (*head)-> next; // cette ligne permet de deplacer la tete vers la case juste en desous dans la pile 
	free(node_precedent); // On supprime on sup la case au dessus 
	return data;
}

void affichePILE(struct node * head){
	struct node * lecteur = head;
	while(lecteur != NULL){
		printf("|%c|\n", lecteur -> data);
		lecteur = lecteur->next;
	}
}

char top(struct node * head){
	return head->data;
}

void clear(struct node ** head){
	//Verifie que la pile est deja vide ou si le pointeur est invalide
	if (head == NULL || *head == NULL)
	{
		return;
	}

	//Pacourt recursivement chaque noed en commencant par le suivant
	struct node * lecteur = *head;
	clear(&(lecteur->next));

	//Libere le noed courant
	free(lecteur);

	//Tres important. Une fois tout les noed liberer, met head a null
	*head = NULL;

}


void Chainee_extra(){
	struct node * ma_pile = NULL;

	printf("La pile attend vos ordres:\n> ");
	char input = getchar();
	char valeur;

	while(input != 'q'){
		if (input == '+'){
			valeur = getchar();
			push(&ma_pile, valeur);
			printf("Charactere %c a ete ajoute\n", valeur);
		}
		if (input == '-'){
			if (empty(ma_pile)){
				printf("La pile est vide!\n");
			}else{
				valeur = pop(&ma_pile);
				printf("Charactere %c a ete supprime\n", valeur);
			}
		}if (input == 't')
		{
			if (!empty(ma_pile))
			{
				printf("TOP = %c\n", top(ma_pile));
			}else{
				printf("La pile est vide.\n");
			}
		}if (input == 'c')
		{
			if (!empty(ma_pile))
			{
				clear(&ma_pile);
			}else{
				printf("La pile est vide.\n");
			}
		}
		getchar();
		printf("> ");
		input = getchar();
	}
	printf("Goodbye\n");
}

void parenthese(){

	FILE * flux = fopen("test.c", "r");
	struct node * la_pile = NULL;
	char data;
	char * strchrc;

	while(fread(&data,sizeof(char),1, flux) == 1){
		// On lit le caratere
		//fread(&data,sizeof(char),1, flux);

		//Si c une parenthe oubrant on emplie
		strchrc = strchr("({[", data);
		if (strchrc != NULL)
		{
			push(&la_pile, data);
		}

		//Si c'est une parenthese fermante, on verifie
		strchrc = strchr(")}]", data);
		if (strchrc != NULL)
		{
			if (empty(la_pile))
			{
				printf("Erreur : Parenthese fermante %c sans parenthese ouvrante correspondante.\n", data);
				fclose(flux);
				return;
			}

			char last = pop(&la_pile);
			if ((data == ')' && last != '(')||
				(data == '}' && last != '{')||
				(data == ']' && last != '[')){
				printf("Erreur : La parenthese ouvrante %c ne correspond pas a %c.\n", data, last);
				fclose(flux);
				return;
			}
		}
	}


	affichePILE(la_pile);

	if (empty(la_pile))
	{
		printf("Toutes les parentheses sont correctement ferme.\n");
	}else{
		printf("Erreur: parenthese ouvrante non ferme\n");
	}

}

void balisage(){

	FILE * flux = fopen("test.html", "r");
	struct node * la_pile = NULL;
	char balise[20];
	char data;
	char * strchrc;

	while(!feof(flux)){
		// On lit le caratere
		fread(&data,sizeof(char),1, flux);

		if(data == '<')
		{
			int index = 0;
			while(data != '>'){
				fread(&balise,sizeof(char),1, flux);
				index++;
			}

		}

		//Si c une parenthe ouvrant on emplie
		strchrc = strchr("({[", data);
		if (strchrc != NULL)
		{
			push(&la_pile, data);
		}

		//Si c'est une parenthese fermante, on verifie
		strchrc = strchr(")}]", data);
		if (strchrc != NULL)
		{
			if (empty(la_pile))
			{
				printf("Erreur : Parenthese fermante %c sans parenthese ouvrante correspondante.\n", data);
				fclose(flux);
				return;
			}

			char last = pop(&la_pile);
			if ((data == ')' && last != '(')||
				(data == '}' && last != '{')||
				(data == ']' && last != '[')){
				printf("Erreur : La parenthese ouvrante %c ne correspond pas a %c.\n", data, last);
				fclose(flux);
				return;
			}
		}
	}


	affichePILE(la_pile);

	if (empty(la_pile))
	{
		printf("Toutes les parentheses sont correctement ferme.\n");
	}else{
		printf("Erreur: parenthese ouvrante non ferme\n");
	}

}
int main(int argc, char const *argv[])
{
	//Chainee_extra();

	//parenthese();
	
	return 0;
}
