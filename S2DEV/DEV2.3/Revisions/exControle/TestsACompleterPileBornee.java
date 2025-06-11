import static org.junit.Assert.assertTrue;   // import static : une facilite offerte depuis java5 (pas besoin de mettre le préfixe)
import static org.junit.Assert.assertFalse;  //
import static org.junit.Assert.assertEquals; //
import static org.junit.Assert.assertNull;   //
import static org.junit.Assert.assertNotNull; // 
import org.junit.Test;
import java.lang.StringBuilder;
import java.util.EmptyStackException;



public class TestsACompleterPileBornee{

	// Rappel : chaque test doit créer une pile fraîche

	// Le pop renvoie le dernier push
	@Test
	public void PushEgalPop(){
		PileBornee pb =new PileBornee(2);
		pb.push(3);
		// System.out.println(pb.contient(3)); //faut c pas  ça on veut meme si ça focntionne
		assertEquals(3, pb.pop());

	}

	// // On ne peut pas pop si la pile est vide
	@Test(expected = EmptyStackException.class)
	public void NonPopSurPileVide(){
		PileBornee pb =new PileBornee(2);
		pb.pop(); //doit echouer si pas de exepted
	}


	// La valeur de l'index correspond au nombre de push moins le nombre de pop
	@Test
	public void IndexVautNombreDePush(){
		PileBornee pb =new PileBornee(3);
		// index=pb.push(4)-pb.pop(); ligne est fausse car index ne renvoie rien
		// System.out.println(index);
		pb.push(2);
		pb.push(3);
		pb.pop();
		assertEquals(1, pb.getIndex());

	}

	// // Contient renvoie faux si n n'est pas dans la pile
	@Test
	public void NeContientPasCeQuonAPasMis(){
		// pb.push(1);
		// System.out.println(pb.contient(2));
		PileBornee pb =new PileBornee(2);
		pb.push(2);
		assertFalse(pb.contient(98));
	}

	// // Contient renvoie faux si n a ete dans la pile mais ne l'est plus
	@Test
	public void NeContientPLusCeQuonAEnleve(){
		PileBornee pb =new PileBornee(1);
		pb.push(12);
		pb.pop();
		// System.out.println(pb.contient(12));
		assertFalse(pb.contient(12));
		
	}


}




// import static org.junit.Assert.*;
// import org.junit.Test;
// import java.util.EmptyStackException;

// public class TestsACompleterPileBornee {

//     // Rappel : chaque test doit créer une pile fraîche

//     // Le pop renvoie le dernier push
//     @Test
//     public void testPushEgalPop() {
//         PileBornee pb = new PileBornee(3);
//         pb.push(42);
//         assertEquals(42, pb.pop());
//     }

//     // On ne peut pas pop si la pile est vide
//     @Test(expected = EmptyStackException.class)
//     public void testNonPopSurPileVide() {
//         PileBornee pb = new PileBornee(2);
//         pb.pop(); // doit échouer
//     }

//     // L'index correspond au nombre de push moins pop
//     @Test
//     public void testIndexVautNombreDePushMoinsPop() {
//         PileBornee pb = new PileBornee(5);
//         pb.push(1);
//         pb.push(2);
//         pb.pop();
//         assertEquals(1, pb.getIndex());
//     }

//     // Contient renvoie faux si n n’est pas dans la pile
//     @Test
//     public void testNeContientPasCeQuOnAPasMis() {
//         PileBornee pb = new PileBornee(3);
//         pb.push(1);
//         assertFalse(pb.contient(2));
//     }

//     // Contient renvoie faux si n a été retiré
//     @Test
//     public void testNeContientPlusCeQuOnAEnleve() {
//         PileBornee pb = new PileBornee(3);
//         pb.push(12);
//         pb.pop();
//         assertFalse(pb.contient(12));
//     }

//     // Test que la pile est vide après initialisation
//     @Test
//     public void testVideApresCreation() {
//         PileBornee pb = new PileBornee(2);
//         assertTrue(pb.vide());
//     }

//     // Test que push d'un entier négatif lève une exception
//     @Test(expected = IllegalArgumentException.class)
//     public void testPushNegatifInterdit() {
//         PileBornee pb = new PileBornee(2);
//         pb.push(-5);
//     }

//     // Test que push au-delà de la capacité échoue
//     @Test(expected = IllegalStateException.class)
//     public void testPushAuDelaDeLaCapacite() {
//         PileBornee pb = new PileBornee(2);
//         pb.push(1);
//         pb.push(2);
//         pb.push(3); // dépasse la taille
//     }
// }
