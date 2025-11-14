package rabinkarp;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.Arrays;

public class RabinKarpTest {

    @Test
    public void testShort() {
        assertEquals(Arrays.asList(0, 2),
                RabinKarp.search("ababc", "ab"));
    }

    @Test
    public void testMedium() {
        assertEquals(Arrays.asList(2, 7, 13),
                RabinKarp.search("aaaaabaaaabaaaaabaa", "aaab"));
    }

    @Test
    public void testLong() {
        assertEquals(
                Arrays.asList(4, 11, 15, 23, 31, 39),
                RabinKarp.search(
                        "abcxabcdabxabcdabcdabcyabcdabcyabcdabcxabcd",
                        "abcd"
                )
        );
    }
}
