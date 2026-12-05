package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import model.ShapeData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonShapeRepository implements ShapeRepository {

    private final Path filePath;
    private final ObjectMapper mapper;

    public JsonShapeRepository(String fileName) {
        this.filePath = Path.of(fileName);

        this.mapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public List<ShapeData> load() {

        if (!Files.exists(filePath)) {
            return List.of();
        }

        try {
            return mapper.readValue(
                    filePath.toFile(),
                    new TypeReference<List<ShapeData>>() {}
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось загрузить данные: " + e.getMessage(),
                    e
            );
        }
    }

    @Override
    public void save(List<ShapeData> shapes) {

        try {
            Path parent = filePath.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            mapper.writeValue(filePath.toFile(), shapes);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось сохранить данные: " + e.getMessage(),
                    e
            );
        }
    }
}
