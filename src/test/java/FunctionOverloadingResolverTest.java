import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Map;
import io.quarkus.qute.Qute;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class FunctionOverloadingResolverTest {
    
    @Test
    void testQuteFmtWithIntegerValues() {        
        String result = Qute.fmt("{my:someFunctionName(a,b)}", Map.of("a", 100, "b", 50));
        System.out.println("Result: " + result);
        assertEquals("Number, Number", result);
    }

    @Test
    void testQuteFmtWithStringAndIntegerValues() {
        String result = Qute.fmt("{my:someFunctionName(a,b)}", Map.of("a", "100", "b", 50));
        System.out.println("Result: " + result);
        assertEquals("String, Number", result);
    }

    @Test
    void testQuteFmtWithStringValues() {
        String result = Qute.fmt("{my:someFunctionName(a,b)}", Map.of("a", "100", "b", "50"));
        System.out.println("Result: " + result);
        assertEquals("String, String", result);
    }
}