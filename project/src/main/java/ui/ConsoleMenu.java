package ui;

import exception.ShapeNotFoundException;

import model.Circle;
import model.Rectangle;
import model.Shape;
import model.ShapeType;

import service.ShapeService;

import java.util.List;

public class ConsoleMenu {

    private final ShapeService service;
    private final InputReader input;

    public ConsoleMenu(
            ShapeService service,
            InputReader input
    ) {
        this.service = service;
        this.input = input;
    }

    public void start() {

        boolean running = true;

        while (running) {

            printMenu();

            int choice = input.readInt("Выберите действие: ");

            switch (choice) {

                case 1 -> addCircle();

                case 2 -> addRectangle();

                case 3 -> showShapes();

                case 4 -> sortShapes();

                case 5 -> findShape();

                case 6 -> removeShape();

                case 0 -> {
                    running = false;
                    System.out.println("Программа завершена.");
                }

                default -> System.out.println(
                        "Такого пункта меню нет!"
                );
            }
        }
    }

    // Вывод меню
    private void printMenu() {

        System.out.println("\n===== ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ =====");
        System.out.println("1. Добавить круг");
        System.out.println("2. Добавить прямоугольник");
        System.out.println("3. Показать все фигуры");
        System.out.println("4. Сортировать по площади");
        System.out.println("5. Найти фигуру по типу");
        System.out.println("6. Удалить фигуру");
        System.out.println("0. Выход");
    }

    private void addCircle() {

        double radius = input.readPositiveDouble(
                "Введите радиус круга: "
        );

        service.addShape(new Circle(radius));

        System.out.println("Круг успешно добавлен.");
    }

    private void addRectangle() {

        double width = input.readPositiveDouble(
                "Введите ширину: "
        );

        double height = input.readPositiveDouble(
                "Введите высоту: "
        );

        service.addShape(new Rectangle(width, height));

        System.out.println("Прямоугольник успешно добавлен.");
    }

    private void showShapes() {

        List<Shape> shapes = service.getAllShapes();

        if (shapes.isEmpty()) {
            System.out.println("Список фигур пуст.");
            return;
        }

        System.out.println("\nСписок фигур:");

        for (int i = 0; i < shapes.size(); i++) {

            Shape shape = shapes.get(i);

            System.out.printf(
                    "%d. %s | площадь: %.2f%n",
                    i + 1,
                    shape.getName(),
                    shape.getArea()
            );
        }
    }

    private void sortShapes() {

        service.sortShapes();

        System.out.println(
                "Фигуры отсортированы по площади."
        );
    }

    private void findShape() {

        System.out.println("1. Круг");
        System.out.println("2. Прямоугольник");

        int choice = input.readInt("Выберите тип фигуры: ");

        ShapeType type;

        if (choice == 1) {
            type = ShapeType.CIRCLE;

        } else if (choice == 2) {
            type = ShapeType.RECTANGLE;

        } else {
            System.out.println("Некорректный тип фигуры.");
            return;
        }

        try {

            Shape shape = service.findByType(type);

            System.out.printf(
                    "Найдена фигура: %s, площадь: %.2f%n",
                    shape.getName(),
                    shape.getArea()
            );

        } catch (ShapeNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }

    private void removeShape() {

        showShapes();

        List<Shape> shapes = service.getAllShapes();

        if (shapes.isEmpty()) {
            return;
        }

        int number = input.readInt(
                "Введите номер фигуры для удаления: "
        );

        try {

            service.removeShape(number - 1);

            System.out.println("Фигура удалена.");

        } catch (IndexOutOfBoundsException e) {

            System.out.println(e.getMessage());
        }
    }
}
