
//Mohammed Zayan namboorimadathil Saju
//Student Number: 3137013


package griffith;

public abstract class Shape {
    private String name;

    // Constructor that sets name
    public Shape(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Abstract methods (no implementation)
    public abstract double area();
    public abstract double perimeter();

    // toString that returns the name
    @Override
    public String toString() {
        return name;
    }
}