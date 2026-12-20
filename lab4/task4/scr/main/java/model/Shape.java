
package model;

import java.util.Objects;

public abstract class Shape {

    private final String name;

    public Shape(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название фигуры не может быть пустым"
            );
        }

        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract double calculateArea();

    @Override
    public String toString() {
        return "Фигура: " + name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Shape shape = (Shape) obj;

        return Objects.equals(name, shape.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }
}
