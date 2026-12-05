import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(4, 6));
        shapes.add(new Circle(2));
        shapes.add(new Rectangle(3, 3));

        System.out.println("Фигуры до сортировки:");

        for (Shape shape : shapes) {
            System.out.printf("%s: площадь = %.2f%n",
                    shape.getName(), shape.getArea());

            System.out.println("Описание: "
                    + shape.getData().type().getDescription());
        }

        Collections.sort(shapes);

        System.out.println("\nФигуры после сортировки:");

        for (Shape shape : shapes) {
            System.out.printf("%s: площадь = %.2f%n",
                    shape.getName(), shape.getArea());
        }
    }
}
