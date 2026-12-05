package service;

import model.Shape;
import model.ShapeType;
import exception.ShapeNotFoundException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public class ShapeService {

    private final List<Shape> shapes = new ArrayList<>();

    // Добавление фигуры
    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    // Получение всех фигур
    public List<Shape> getAllShapes() {
        return List.copyOf(shapes);
    }

    // Поиск фигуры по типу
    public Shape findByType(ShapeType type)
            throws ShapeNotFoundException {

        for (Shape shape : shapes) {

            if (shape.getData().type() == type) {
                return shape;
            }
        }

        throw new ShapeNotFoundException(
                "Фигура типа " + type.getDisplayName() + " не найдена!"
        );
    }

    // Получение фигуры по индексу
    public Shape getByIndex(int index) {

        if (index < 0 || index >= shapes.size()) {
            throw new NoSuchElementException(
                    "Фигура с индексом " + index + " не найдена!"
            );
        }

        return shapes.get(index);
    }

    // Сортировка фигур по площади
    public void sortShapes() {
        Collections.sort(shapes);
    }
}
