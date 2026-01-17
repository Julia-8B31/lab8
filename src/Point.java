
public final class Point implements Shape<Point> {
    private final Vector2D position;
    public Point(Vector2D position) {
        this.position = position;
    }

    public Vector2D getPosition() {
        return position;
    }

    public Point translate(Vector2D vector) {
        return new Point(position.add(vector));
    }




    @Override
    public void draw() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return java.util.Objects.equals(position, point.position);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(position);
    }
}
