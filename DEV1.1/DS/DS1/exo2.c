#include <stdio.h>

int main(int argc, char const *argv[])
{	
	//Exercice 2
	int heu = 5;
	int min = 45;
	int sec = 32;
	printf("5h 45min 32s vaut %d\n", (heu * 3600) + (min * 60) + sec);

	// 2-
	int seconde = 25342;
	int heure = seconde/3600;
	int minute = (seconde%3600) / 60;
	int reste = ((seconde%3600) / 60) % 60;
	printf("%d seconde vaut %dh %dmin %dsec \n", seconde,heure, minute, reste );

	

	return 0;
}