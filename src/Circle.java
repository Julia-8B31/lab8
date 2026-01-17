public final class Circle implements FullShape<Circle> {
    private final Vector2D center;
    private final double radius;

    public Circle(Vector2D center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    @Override
    public Circle translate(Vector2D vector) {
        return new Circle(center.add(vector), radius);
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }


    public Circle scale(double factor) {
        return new Circle(center, radius * factor);
    }

    @Override
    public void draw() {

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(circle.radius, radius) == 0 &&
                java.util.Objects.equals(center, circle.center);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(center, radius);
    }
}
