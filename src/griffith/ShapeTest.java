//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ShapeTest {
	    
	    @Test
	    public void testRhombus() {
	        Rhombus r = new Rhombus("TestRhombus", 4.0, 30.0);
	        
	        assertEquals("TestRhombus (side = 4.0, angle = 30.0°)", r.toString());
	        assertEquals(8.0, r.area(), 0.1);           // 4*4*sin(30°)
	        assertEquals(16.0, r.perimeter(), 0.1);     // 4*side
	    }
	}
