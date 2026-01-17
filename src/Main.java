public class Main {
    public static void main(String[] args) {
        Group group = new Group();
        group.add(new Circle(new Vector2D(5, 5), 3));
        // Используем правильный конструктор Rectangle
        group.add(new Rectangle(new Vector2D(2, 2), 4, 3, 0));

        Group translatedGroup = group.translate(new Vector2D(1, 1));
        System.out.println("Площадь перенесённой группы: " + translatedGroup.area());

        System.out.println("Удаляем первую фигуру:");
        translatedGroup.remove(0);
        System.out.println("Оставшаяся площадь: " + translatedGroup.area());


    }
}