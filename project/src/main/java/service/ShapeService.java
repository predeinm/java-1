package service;

import exception.ShapeNotFoundException;

import model.Shape;
import model.ShapeData;
import model.ShapeType;

import repository.ShapeRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShapeService {

    private final List<Shape> shapes = new ArrayList<>();
    private final ShapeRepository repository;
    private final ShapeFactory factory;

    public ShapeService(
            ShapeRepository repository,
            ShapeFactory factory
    ) {
        this.repository = repository;
        this.factory = factory;

        loadShapes();
    }

    public void addShape(Shape shape) {

        if (shape == null) {
            throw new IllegalArgumentException(
                    "Нельзя добавить пустую фигуру!"
            );
        }

        shapes.add(shape);
        saveShapes();
    }

    public List<Shape> getAllShapes() {
        return List.copyOf(shapes);
    }

    public Shape findByType(ShapeType type)
            throws ShapeNotFoundException {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Тип фигуры не может быть пустым!"
            );
        }

        for (Shape shape : shapes) {

            if (shape.getData().type() == type) {
                return shape;
            }
        }

        throw new ShapeNotFoundException(
                "Фигура типа " + type.getDisplayName() + " не найдена!"
        );
    }

    public void removeShape(int index) {

        if (index < 0 || index >= shapes.size()) {
            throw new IndexOutOfBoundsException(
                    "Фигуры с таким номером не существует!"
            );
        }

        shapes.remove(index);
        saveShapes();
    }

    public void sortShapes() {
        Collections.sort(shapes);
        saveShapes();
    }

    private void loadShapes() {

        List<ShapeData> data = repository.load();

        for (ShapeData item : data) {
            shapes.add(factory.createShape(item));
        }
    }

    private void saveShapes() {

        List<ShapeData> data = shapes.stream()
                .map(Shape::getData)
                .toList();

        repository.save(data);
    }
}
