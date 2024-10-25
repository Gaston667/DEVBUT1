#include <stdio.h>

int main(void) {
  /*
  1. Billevesées 
    le programe est correcte.

    au depart x vaut 3, comme le langage c interprete la ligne 7 
    comme une affectation et âs une comparaison. Alors la valeuru de x change et c vaut 2. la boucle et 
    elle s'execute. Meme probleme pour les conditions suivante.
  */

/*
  int x=3;               

  if (x=2) {
    printf("x vaut 2\n");   
  } else {
    printf("x est different de 2\n");              
  }
 
  printf("%d\n", x);                                          
 
  if (x=0) {
    printf("x vaut 0\n");                                         
  } else {
    printf("x est different de 0\n");          
  }
 
  printf("%d\n", x);    
*/
////////////////////////////////////////////////////                              
  
  //Triple
  /*int entier;
  int multiple;
  printf("entier = ");
  scanf("%d",&entier);
  switch(entier%3){
    default: printf("ssidjsidusidusidusi \n");
    case 0: multiple = entier; break;
    case 1: multiple = entier-1; break;
    case 2: multiple = entier+1; break; 
  }
  printf("le multiple le plus proche est %d \n",multiple);*/


///////////////////////////////////////////////////////////

  // 3. Produit

  /*float reel1 =0 ;
  float reel2 =0;
  printf("reel1 = ");
  scanf("%f",&reel1);
  printf("reel2 = ");
  scanf("%f",&reel2);

  if ((reel1 < 0 && reel2 > 0 )|| (reel1 > 0 && reel2 < 0)){
    printf("Le signe est negatif(-)\n");
  }else{
    printf("Le signe est postif (+)\n");
  }*/

//////////////////////////////////////////////////////////

  // 4.Ordre
  int a;
  int b;
  int c;

  printf("entier-1 = ");
  scanf("%d",&a);

  printf("entier-2 = ");
  scanf("%d",&b);

  printf("entier-3 = ");
  scanf("%d",&c);

  if ((a<b) && (a<c))
  {
    if (b<c) 
    {
      printf("%d, %d, %d\n", a, b, c);
    }else{
      printf("%d, %d, %d\n", a, c, b);
    }
  }

  if ((b<a) && (b<c))
  {
    if (a<c) 
    {
      printf("%d, %d, %d\n", b, a, c);
    }else{
      printf("%d, %d, %d\n", b, c, a);
    }
  }

  if ((c<a) && (c<b))
  {
    if (a<b) 
    {
      printf("%d, %d, %d\n", c, a, b);
    }else{
      printf("%d, %d, %d\n", c, b, a);
    }
  }

  
  return 0;
}


