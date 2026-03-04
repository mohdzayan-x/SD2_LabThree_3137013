//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

public class Rhombus extends Shape {
    private double side;
    private double angleInDegrees;

    public Rhombus(String name, double side, double angleInDegrees) {
        super(name);
        this.side = side;
        this.angleInDegrees = angleInDegrees;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public double getAngleInDegrees() {
        return angleInDegrees;
    }

    public void setAngleInDegrees(double angleInDegrees) {
        this.angleInDegrees = angleInDegrees;
    }

    @Override
    public double area() {
        return side * side * Math.sin(Math.toRadians(angleInDegrees));
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return super.toString() + " (side = " + side + ", angle = " + angleInDegrees + "°)";
    }
}