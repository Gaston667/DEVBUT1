
/* 
Reponse aux question:

	Dans quel package peut-on trouver la classe String ? 

		On trouve le classe String dans le package java.lang.

	De quelle classe herite-t-elle ? 

		Elle herite de la Classe Object .

	Combien de methodes sont transmises par la classe mere ? 
		La classe Objet transmet 8 methode a sa classe fille String.
			clone, finalize, getClass, notify, notifyAll, wait, wait, wait.

	Sur celles-ci, combien sont redefinies ?
		Il y'a la methode toString(), hashCode(), equals().
		Elle sont au nommbre de 3.

*/

public class Documentation{
	public static void main(String[] args) {

		/*
		for (String arg : args ) {
			System.out.println(arg.toUpperCase()); //toUpperCase pour les majuscules
		}*/

		for (String arg : args ) {
			int argEnOctal = Integer.parseUnsignedInt(arg, 8);
			System.out.println(Integer.toHexString(argEnOctal));
		}
	}
}