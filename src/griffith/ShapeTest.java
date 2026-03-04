//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ShapeTest {
	    
	@Test
	public void testIntegration() {
	    ArrayList<Shape> shapes = new ArrayList<>();
	    
	    // Add two of each subclass (as required)
	    shapes.add(new Circle("C1", 3.5));
	    shapes.add(new Circle("C2", 1.0));
	    shapes.add(new Rhombus("R1", 4.0, 30.0));
	    shapes.add(new Rhombus("R2", 5.0, 90.0));
	    shapes.add(new RightAngledTriangle("T1", 3.0, 4.0));
	    shapes.add(new RightAngledTriangle("T2", 5.0, 12.0));
	    
	    // List of expected values (4 marks requirement)
	    ArrayList<Double> expectedAreas = new ArrayList<>();
	    expectedAreas.add(Math.PI * 3.5 * 3.5);
	    expectedAreas.add(Math.PI * 1.0 * 1.0);
	    expectedAreas.add(8.0);
	    expectedAreas.add(25.0);
	    expectedAreas.add(6.0);
	    expectedAreas.add(30.0);
	    
	    ArrayList<Double> expectedPerimeters = new ArrayList<>();
	    expectedPerimeters.add(2 * Math.PI * 3.5);
	    expectedPerimeters.add(2 * Math.PI * 1.0);
	    expectedPerimeters.add(16.0);
	    expectedPerimeters.add(20.0);
	    expectedPerimeters.add(12.0);
	    expectedPerimeters.add(30.0);
	    
	    // Loop through shapes and test (polymorphism)
	    for (int i = 0; i < shapes.size(); i++) {
	        Shape s = shapes.get(i);
	        assertEquals(expectedAreas.get(i), s.area(), 0.1);
	        assertEquals(expectedPerimeters.get(i), s.perimeter(), 0.1);
	    }
	}
	}
