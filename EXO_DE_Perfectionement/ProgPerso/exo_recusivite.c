#include <stdint.h>
#include <stdio.h>
#include <string.h>


int factorielle(int n){
	int res;
	if (n == 0)
	{
		return 1;
	}

	res = n*factorielle(n-1);

	return res;
}

int sommeDes_nPremierNombre(int n){
	int res;
	if (n == 0)
	{
		return 0;
	}

	res = n + sommeDes_nPremierNombre(n - 1);

	return res;
}

int puissance(int a, int b){
	int res;
	if (b == 0)
	{
		return 1;
	}
	/*if (a == 0) // je pense que cette condition est inutile 
	{
		return 0;
	}*/

	res = a * puissance(a, b-1);

	return res;
}

int Fibonacci(int n){
	int res;
	if (n == 0)
	{
		return 0;
	}
	if (n == 1)
	{
		return 1;
	}

	res = Fibonacci(n-1) + Fibonacci(n-2);

	return res;
}

int nbr_chiffre(int n){
	int res = 0;
	if (n == 0)
	{
		return 0;
	}

	res = nbr_chiffre(n/10)+1;

	return res;

}
void reverse(char t[]){

	if(*t == '\0'){
		return;
	}else{
		reverse(t+1);
		printf("%c", *t);
	}
}

void binaire(int n){
	if(n == 0){
		return;
	}

	binaire(n/2);
	printf("%d", n%2);
}

int main() { 
// Tests 
	printf("Factorielle de 5 : %d\n", factorielle(5)); 
	printf("Somme des 5 premiers nombres : %d\n", sommeDes_nPremierNombre(5));
	printf("2^3 : %d\n", puissance(2, 3)); 
	printf("Fibonacci(5) : %d\n", Fibonacci(5)); 
	printf("Nombre de chiffres de 12345 : %d\n", nbr_chiffre(12345)); 
	reverse("chat");  
	printf("\nBinaire de 3 : "); 
	binaire(3); 
	printf("\n"); 
	return 0; 
}  