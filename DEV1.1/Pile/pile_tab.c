#include <stdio.h>
#include <stdlib.h>

int max = 100;
int top = -1;

void empty(char tab[]){
	return top == -1;
}

void push(char tab[])