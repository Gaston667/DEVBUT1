import static org.junit.Assert.assertEquals;
import org.junit.Test;
public class TestLargest {
   
    // R : Range (valeurs normales, min, max)
    @Test
    public void testRange() {
        assertEquals(100, Largest.largest(new int[] {10,100,70}));
        assertEquals(0, Largest.largest(new int[] {-1,0,-3}));
    }

    // I : Invalid (valeurs interdites)
    @Test(expected = NullPointerException.class)
    public void testInvalid_null() {
        assertEquals(100, Largest.largest(null));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testInvalid_empty() {
        assertEquals(0, Largest.largest(new int[] {}));
    }


    // G : Good values (cas classiques)
    @Test
    public void testGood(){
        assertEquals(97, Largest.largest(new int[] {20, 25, 74, 97, 30}));
        assertEquals(-3, Largest.largest(new int[] {-20, -3, -74, -30}));
    }

    // H : High values (valeurs extrêmes)
    @Test 
    public void testHigh(){
        int[] big =new int[10_000_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = i;
        }
        assertEquals(9_999_999, Largest.largest(big));
    }

    // T : Time / performance
    @Test(timeout = 100) // en millisecondes

    // B : Boundaries (bords de tableau)
    @Test
    public void testBoundaries() {
        assertEquals(9, Largest.largest(new int[] {9,8,7}));
        assertEquals(7, Largest.largest(new int[] {6,5,7}));
    }



}