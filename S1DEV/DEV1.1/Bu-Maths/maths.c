#include <stdlib.h>
#include <stdio.h>
#include <math.h>


void affiche_formule(){
	// Calcule la racine carré de la valeur absolue de ln(0.5)
	double rval = sqrt(fabs(log(0.5)));
	printf("La racine carre de la valeur absolue de ln(0.5) =  %lf\n", rval);

	// Calcule sinus de pi / 6
	double sinuspi = sin(M_PI / 6);
	printf("sinus de pi / 6 =  %lf\n", sinuspi);

	// Calcule arctan de 13 à la puisssance 2
	double arctan = atan(pow(13, 2));
	printf("L'arctangente de 13 a la puisssance 2 =  %lf\n", arctan);

	// Calcule expo de (e^-1)^4
	double expo = pow(exp(pow(M_E, -1)), 4);
	printf("expo de (e^-1)^4 =  %lf\n", expo);

	// Calculer ln(-3)
	double ln = log(-3);
	printf("ln(-3) =  %lf\n", ln);

	// Racine carré de 2
	double racine = sqrt(2);
	printf("Racine carre de 2 =  %lf\n", racine);
}

void distance_entre_2_points(){
	float res;
	float xa = 0;
	float ya = 0;
	float xb = 0;
	float yb = 0;
	printf("Entrez les coordonnees de deux points (A et B) du plan:\n");
	printf("Entrez Les coordonnees de A(xA, yA\n");
	printf("Xa espace Ya : ");
	scanf("%f %f", &xa, &ya);
	printf("Entrez Les coordonnees de B(xB, yB\n");
	printf("Xb espace Yb : ");
	scanf("%f %f", &xb, &yb);
	res = sqrt(pow((xb - xa),2) + pow(yb -ya,2));
	printf("La Distance entre A(%.2f, %.2f) et B(%.2f, %.2f) = %.2f\n", xa, ya, xb, yb, res);
}

void convertisseur_coordonnee_polaire_en_abscisse(){
	float x;
	float y;
	float d0 = 0;
	float teta = 0;
	printf("Entrez les coordonnees polaire d'un point A(d0, teta) du plan:\n");
	printf(">> d0 espace teta : ");
	scanf("%f %f", &d0, &teta);
	x = d0 * cos(teta);
	y = d0 * sin(teta);

	printf(">> Les coordonnees polaire de A(%.2f, %.2f) \n >> correspondent a  (%.2f %.2f) en coordonnees cartesiennes\n", d0, teta, x, y);
}

void decomposeur_nombre(){
	double reel = 0;
	int unite = 0;
	int dixieme = 0;
	printf("Entrez un reel : ");
	scanf("%lf", &reel);
	printf("%lf\n", reel);
	int partie_entiere = trunc(reel);;
	unite = partie_entiere % 10;
	dixieme = partie_entiere % ;
	printf("chiffre des unites : %d\n", unite);
	printf("chiffre des dixiemes : %d\n", dixieme);
}

int main(int argc, char const *argv[])
{
	// Formules
		//affiche_formule();
	// Distance
		//distance_entre_2_points();
	// Arctique
		//convertisseur_coordonnee_polaire_en_abscisse();
	// Chiffres
		decomposeur_nombre();

	return 0;
}