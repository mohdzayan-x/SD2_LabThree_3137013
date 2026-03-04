//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ShapeTest {
	@Test
	public void testCircle() {
	    Circle c = new Circle("TestCircle", 3.5);
	    
	    // Test toString
	    assertEquals("TestCircle (radius = 3.5)", c.toString());
	    
	    // Test area and perimeter with epsilon 0.1
	    assertEquals(Math.PI * 3.5 * 3.5, c.area(), 0.1);
	    assertEquals(2 * Math.PI * 3.5, c.perimeter(), 0.1);
	}
}