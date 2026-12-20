package app;

import model.Shape;
import model.Circle;
import model.Rectangle;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ ===\n");

        Shape shape = new Circle(5);

        System.out.println("Переменная родительского типа:");
        System.out.println(shape);
        System.out.println("Площадь: " + shape.calculateArea());

        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Circle(3),
                new Rectangle(2, 8)
        };

        System.out.println("\nМассив геометрических фигур:");

        for (Shape currentShape : shapes) {
            System.out.println(currentShape);
            System.out.println(
                    "Площадь: " + currentShape.calculateArea()
            );
            System.out.println("------------------------");
        }

        System.out.println("\nДемонстрация toString():");

        Circle circle1 = new Circle(5);
        System.out.println(circle1.toString());

        System.out.println("\nДемонстрация equals():");

        Circle circle2 = new Circle(5);
        Circle circle3 = new Circle(7);

        System.out.println(
                "Круг 1 равен кругу 2: "
                        + circle1.equals(circle2)
        );

        System.out.println(
                "Круг 1 равен кругу 3: "
                        + circle1.equals(circle3)
        );

        System.out.println("\nДемонстрация hashCode():");

        System.out.println(
                "Хеш-код круга 1: " + circle1.hashCode()
        );

        System.out.println(
                "Хеш-код круга 2: " + circle2.hashCode()
        );

        System.out.println("\nПроверка конструктора:");

        try {
            Circle invalidCircle = new Circle(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Rectangle invalidRectangle = new Rectangle(0, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

