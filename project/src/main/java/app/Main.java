package app;

import repository.JsonShapeRepository;
import repository.ShapeRepository;

import service.ShapeFactory;
import service.ShapeService;

import ui.ConsoleMenu;
import ui.InputReader;

public class Main {

    public static void main(String[] args) {

        ShapeRepository repository =
                new JsonShapeRepository("data/shapes.json");

        ShapeFactory factory = new ShapeFactory();

        ShapeService service =
                new ShapeService(repository, factory);

        InputReader input = new InputReader();

        ConsoleMenu menu = new ConsoleMenu(service, input);

        try {
            menu.start();

        } finally {
            input.close();
        }
    }
}
