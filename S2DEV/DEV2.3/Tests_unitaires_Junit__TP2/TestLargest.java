import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class TestLargest {
    
    @Test
    public void testSimple() {
        assertEquals(9, Largest.largest(new int[] {9,8,7}));
    }

    @Test (expected= NullPointerException.class)
    public void testSurPointeurNull(){
        Largest.largest(null);
    }

    @Test
    public void testUnSuelArgument() {
        assertEquals(15, Largest.largest(new int[] {15}));
    }

    @Test
    public void testValeurNegative() {
        assertEquals(-1, Largest.largest(new int[] {-1,-8,-70,-90}));
    }

    @Test (expected= IllegalArgumentException.class)
    public void testillegaleArgument() {
        Largest.largest(new int[] {});
    }

}
