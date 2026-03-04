//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ShapeTest {
	    
	@Test
	public void testRightAngledTriangle() {
	    RightAngledTriangle t = new RightAngledTriangle("TestTriangle", 3.0, 4.0);
	    
	    assertEquals("TestTriangle (legs = 3.0, 4.0)", t.toString());
	    assertEquals(6.0, t.area(), 0.1);      // (3*4)/2
	    assertEquals(12.0, t.perimeter(), 0.1); // 3+4+5
	}
	}
