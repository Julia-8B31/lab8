import java.util.ArrayList;
import java.util.List;

public class Group implements FullShape<Group> {
    private final List<Shape> shapes = new ArrayList<>();

    public void add(Shape shape) {
        shapes.add(shape);
    }

    public void remove(Shape  shape) {
        shapes.remove(shape);
    }

    public Shape get(int index) {
        return shapes.get(index);
    }

    public void remove(int index) {
        shapes.remove(index);
    }

    public List<Shape> getShapes() {
        return new ArrayList<>(shapes);
    }

    @Override
    public void draw() {
        for (Shape  shape : shapes) {
            shape.draw();
        }
    }

    @Override
    public Group translate(Vector2D vector) {
        Group newGroup = new Group();
        for (Shape shape : shapes) {
            Translatable<?> translatable = (Translatable<?>) shape;
            newGroup.add((Shape) translatable.translate(vector));
        }
        return newGroup;
    }

    @Override
    public Group scale(double factor) {
        Group newGroup = new Group();
        for (Shape shape : shapes) {
            if (shape instanceof Scalable<?> scalable) {
                newGroup.add((Shape) scalable.scale(factor));
            } else {
                newGroup.add(shape);
            }
        }
        return newGroup;
    }

    @Override
    public double area() {
        double totalArea = 0;
        for (Shape  shape : shapes) {
            if (shape instanceof HasArea) {
                totalArea += ((HasArea) shape).area();
            }
        }
        return totalArea;
    }

    @Override
    public double perimeter() {
        double totalPerimeter = 0;
        for (Shape  shape : shapes) {
            if (shape instanceof HasPerimeter) {
                totalPerimeter += ((HasPerimeter) shape).perimeter();
            }
        }
        return totalPerimeter;
    }
}
