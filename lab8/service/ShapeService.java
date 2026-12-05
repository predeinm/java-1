package service;

import model.Shape;
import model.ShapeType;
import model.ShapeData;
import model.Circle;
import model.Rectangle;

import exception.ShapeNotFoundException;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public class ShapeService {

    private final List<Shape> shapes = new ArrayList<>();

    private final Path filePath = Path.of("data", "shapes.json");

    private final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public ShapeService() {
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

    public Shape getByIndex(int index) {

        if (index < 0 || index >= shapes.size()) {

            throw new NoSuchElementException(
                    "Фигура с индексом " + index + " не найдена!"
            );
        }

        return shapes.get(index);
    }

    public void sortShapes() {

        Collections.sort(shapes);

        saveShapes();
    }

    private void saveShapes() {

        try {

            Files.createDirectories(filePath.getParent());

            List<ShapeData> data = shapes.stream()
                    .map(Shape::getData)
                    .toList();

            mapper.writeValue(filePath.toFile(), data);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Не удалось сохранить фигуры: " + e.getMessage(),
                    e
            );
        }
    }

    // Загрузка фигур из JSON
    private void loadShapes() {

        if (!Files.exists(filePath)) {
            return;
        }

        try {

            List<ShapeData> data = mapper.readValue(
                    filePath.toFile(),
                    new TypeReference<List<ShapeData>>() {}
            );

            for (ShapeData item : data) {

                Shape shape = switch (item.type()) {

                    case CIRCLE ->
                            new Circle(item.firstDimension());

                    case RECTANGLE ->
                            new Rectangle(
                                    item.firstDimension(),
                                    item.secondDimension()
                            );
                };

                shapes.add(shape);
            }

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Не удалось загрузить фигуры: " + e.getMessage(),
                    e
            );
        }
    }
}
