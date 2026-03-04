//Mohammed zayan namboorimadathil saju
//Student Number: 3137013

package griffith;

public class RightAngledTriangle extends Shape {
    private double legA;
    private double legB;

    public RightAngledTriangle(String name, double legA, double legB) {
        super(name);
        this.legA = legA;
        this.legB = legB;
    }

    public double getLegA() {
        return legA;
    }

    public void setLegA(double legA) {
        this.legA = legA;
    }

    public double getLegB() {
        return legB;
    }

    public void setLegB(double legB) {
        this.legB = legB;
    }

    @Override
    public double area() {
        return (legA * legB) / 2;
    }

    @Override
    public double perimeter() {
        return legA + legB + Math.sqrt(legA * legA + legB * legB);
    
    }

    @Override
    public String toString() {
        return super.toString() + " (legs = " + legA + ", " + legB + ")";
    }
}