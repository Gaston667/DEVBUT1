#include <stdio.h>

// Tri par sélection (Selection Sort)
void selectionSort(int arr[], int n) {
    int i, j, minIdx;
    for (i = 0; i < n - 1; i++) {
        // Trouver l'indice du plus petit élément dans le tableau non trié
        minIdx = i;
        for (j = i + 1; j < n; j++) {
            if (arr[j] < arr[minIdx]) {
                minIdx = j;
            }
        }

        // Échanger l'élément le plus petit avec le premier élément non trié
        int temp = arr[minIdx];
        arr[minIdx] = arr[i];
        arr[i] = temp;
    }
}

// Tri à bulles (Bubble Sort)
void bubbleSort(int arr[], int n) {
    int i, j;
    for (i = 0; i < n - 1; i++) {
        // Effectuer des comparaisons entre les éléments adjacents
        for (j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                // Échanger si l'élément courant est plus grand que le suivant
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// Tri par insertion (Insertion Sort)
void insertionSort(int arr[], int n) {
    int i, key, j;
    for (i = 1; i < n; i++) {
        // Prendre le premier élément non trié comme "clé"
        key = arr[i];
        j = i - 1;

        // Déplacer les éléments du tableau trié qui sont plus grands que la clé
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }

        // Insérer la clé à sa position correcte dans le tableau trié
        arr[j + 1] = key;
    }
}

// Fonction principale pour tester les algorithmes de tri
int main() {
    int arr1[] = {64, 34, 25, 12, 22, 11, 90};
    int arr2[] = {64, 34, 25, 12, 22, 11, 90};
    int arr3[] = {64, 34, 25, 12, 22, 11, 90};
    int n = sizeof(arr1) / sizeof(arr1[0]);

    // Tester le tri par sélection
    selectionSort(arr1, n);
    printf("Tri par sélection : ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr1[i]);
    }
    printf("\n");

    // Tester le tri à bulles
    bubbleSort(arr2, n);
    printf("Tri à bulles : ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr2[i]);
    }
    printf("\n");

    // Tester le tri par insertion
    insertionSort(arr3, n);
    printf("Tri par insertion : ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr3[i]);
    }
    printf("\n");

    return 0;
}
