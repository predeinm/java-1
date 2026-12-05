package repository;

import model.ShapeData;

import java.util.List;

public interface ShapeRepository {

    List<ShapeData> load();

    void save(List<ShapeData> shapes);
}
