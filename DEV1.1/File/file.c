#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

// Définition d'un nœud de la liste chaînée
struct Node {
    int data;
    struct Node *next;
};
// Vérifier si la file est vide
bool isEmpty(struct Node *queue) {
    return queue == NULL;
}

// Ajouter un élément à la file (push)
void push(struct Node **queue, int value) {
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node));
    if (!newNode) {
        perror("Erreur d'allocation mémoire");
        exit(EXIT_FAILURE);
    }
    newNode->data = value;
    newNode->next = NULL;

    if (*queue == NULL) {
        *queue = newNode;
    } else {
        struct Node *temp = *queue;
        while (temp->next != NULL) {
            temp = temp->next;
        }
        temp->next = newNode;
    }
}

void affiche_file(struct Node * queue){
    struct Node * lecteur = queue;
    printf("[");
    while(!isEmpty(lecteur)){
        if ( lecteur->next == NULL)
        {
            printf(" %d", lecteur->data);
        }else{
            printf(" %d", lecteur->data);
        }
        
        lecteur = lecteur->next;
    }
    printf(" ]\n");
}

// Retirer un élément de la file (pop)
int pop(struct Node **queue) {
    if (*queue == NULL) {
        fprintf(stderr, "Erreur : la file est vide\n");
        exit(EXIT_FAILURE);
    }

    struct Node *temp = *queue;
    int value = temp->data;
    *queue = (*queue)->next;
    free(temp);
    return value;
}

// Obtenir l'élément en tête de la file (top)
int top(struct Node *queue) {
    if (queue == NULL) {
        fprintf(stderr, "Erreur : la file est vide\n");
        exit(EXIT_FAILURE);
    }
    return queue->data;
}

// Vider la file (clear)
void clear(struct Node **queue) {
    while (*queue != NULL) {
        pop(queue);
    }
}


// Fonction principale pour tester
int main() {
    struct Node *ma_file = NULL;

    printf("La file attend vos ordres:\n> ");
    char input = getchar();
    char valeur = 0;

    while(input != 'q'){
        if (input == '+'){
            valeur = getchar();
            push(&ma_file, valeur);
            printf("Charactere %c a ete ajoute\n", valeur);
        }
        if (input == '-'){
            if (isEmpty(ma_file)){
                printf("La pile est vide!\n");
            }else{
                valeur = pop(&ma_file);
                printf("Charactere %c a ete supprime\n", valeur);
            }
        }if (input == 't')
        {
            if (!isEmpty(ma_file))
            {
                printf("TOP = %c\n", top(ma_file));
            }else{
                printf("La pile est vide.\n");
            }
        }if (input == 'c')
        {
            if (!isEmpty(ma_file))
            {
                clear(&ma_file);
            }else{
                printf("La pile est vide.\n");
            }
        }
        getchar();
        printf("> ");
        input = getchar();
    }
    printf("Goodbye\n");
    affiche_file(ma_file);
    return 0;
}
