#include <stdlib.h>
#include <stdio.h>
#include<graph.h>

int Fibonacci_n(int n){
	// Cas de base ou condition d'arrêt
	if (n == 0)
		return 0;
	if (n == 1)
		return 1;

	// Cas Général 
	return Fibonacci_n(n-1) + Fibonacci_n(n-2);
}

void Fibonacci_m(int m){

	// Cas de base ou condition d'arrêt
	if (m <= 1){
		printf("U%d = %d\n", 0, 0);
		printf("U%d = %d\n", 1, 1);
	}
	else{
		// Cas Général
		Fibonacci_m(m-1);
		printf("U%d = %d\n", m,Fibonacci_n(m));
	}
}


void affiche_tab(float tab[], int taille){
	if (taille > 0)
	{
		printf("evolution de taille-1 = %d\n", taille-1);
		affiche_tab(tab, taille - 1);
		printf("%.2f, ", tab[taille - 1]);
	}
}

int main(int argc, char const *argv[])
{
	//Fibonacci 
		//affiche n-ième terme 
		//printf("%d\n", Fibonacci_n(30));

		//affiche m premier terme
		//Fibonacci_m(50);

	//Tableau
		float tab[6] = {0.5, 3.64, 3, 0.97, 0.23, 554};
		affiche_tab(tab, 6);
		printf("\n");



	
	return 0;
}
