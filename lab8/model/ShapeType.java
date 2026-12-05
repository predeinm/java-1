package model;

public enum ShapeType {

    CIRCLE("Круг", "Фигура с круглой формой"),
    RECTANGLE("Прямоугольник", "Фигура с четырьмя сторонами");

    private final String displayName;
    private final String description;

    ShapeType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
