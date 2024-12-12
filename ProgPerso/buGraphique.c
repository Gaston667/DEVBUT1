#include<stdlib.h>
#include<graph.h>
 
void RemplirTriangle(
	int x,
	int y,
	int xx,
	int yy,
	int xxx,
	int yyy);

int main()
{
    InitialiserGraphique();
    CreerFenetre(10,10,500,500);
    EcrireTexte(10,100,"Hello AYOUB et son triagle!",2);
    Touche();
    FermerGraphique();
    RemplirTriangle(0, 4, 3, 2);
    return EXIT_SUCCESS;
}