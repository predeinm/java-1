package app;

import model.Circle;
import model.Rectangle;
import model.Shape;
import model.ShapeData;
import model.ShapeType;

import service.ShapeService;

import exception.ShapeNotFoundException;
import exception.InvalidShapeException;

import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {

        ShapeService service = new ShapeService();

        if (service.getAllShapes().isEmpty()) {

            service.addShape(new Circle(5));
            service.addShape(new Rectangle(4, 6));
            service.addShape(new Circle(2));
            service.addShape(new Rectangle(3, 3));
        }

        System.out.println("Сохранённые фигуры:");

        for (Shape shape : service.getAllShapes()) {

            System.out.printf(
                    "%s: площадь = %.2f%n",
                    shape.getName(),
                    shape.getArea()
            );
        }

        service.sortShapes();

        System.out.println("\nФигуры после сортировки:");

        for (Shape shape : service.getAllShapes()) {

            System.out.printf(
                    "%s: площадь = %.2f%n",
                    shape.getName(),
                    shape.getArea()
            );
        }

        System.out.println("\nПроверка поиска фигуры:");

        ShapeService emptyService = new ShapeService();

        try {

            emptyService.findByType(ShapeType.CIRCLE);

        } catch (ShapeNotFoundException e) {

            System.out.println("Ошибка поиска: " + e.getMessage());
        }

        System.out.println("\nПроверка индекса:");

        try {

            service.getByIndex(100);

        } catch (NoSuchElementException e) {

            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\nПроверка радиуса:");

        try {

            new Circle(-5);

        } catch (IllegalArgumentException e) {

            System.out.println("Ошибка размера: " + e.getMessage());
        }

        System.out.println("\nПроверка параметров круга:");

        try {

            new ShapeData(ShapeType.CIRCLE, 5, 10);

        } catch (InvalidShapeException e) {

            System.out.println("Ошибка фигуры: " + e.getMessage());
        }
    }
}
