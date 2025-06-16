import static org.junit.Assert.assertTrue;   // import static : une facilite offerte depuis java5 (pas besoin de mettre le prsfixe)
import static org.junit.Assert.assertFalse;  //
import static org.junit.Assert.assertEquals; //
import static org.junit.Assert.assertNull;   //
import static org.junit.Assert.assertNotNull;   // 
import org.junit.Test;
import java.lang.StringBuilder;
import java.util.EmptyStackException;



public class TestPolynomeACompleter{

	@Test
	public void OnCreeUnPolynomeSimple(){
		Polynome p =new Polynome(new int[] {1,2,3});
	}

	@Test(expected = NullPointerException.class)
	public void OnCreeUnPolynomeAPartirDeNull(){
		Polynome p =new Polynome(null);
		//assertEquals(3, p.degre());
	}

	@Test
	public void DegreEstCorrect(){
		Polynome p =new Polynome(new int[] {1,2,3});
		assertEquals(2, p.degre());
	}

	@Test
	public void OnAfficheLePolynomeNul(){ // BUGFIX j'ai rajouter le void 
		Polynome p =new Polynome(new int[] {0});
		System.out.println(p);
	}

	//attention le polynome nul n'est pas null
	@Test
	public void DegrePolynomeNul(){
		Polynome p =new Polynome(new int[] {0});
		assertEquals(-1, p.degre());

	}

	@Test
	public void AddEstCommutatif(){
		Polynome p =new Polynome(new int[] {2,1});
		Polynome pm =new Polynome(new int[] {3,2});
	}	


	@Test
	public void EvaluerLaSommeEstEgalASommerLesEvaluations(){

	}
}