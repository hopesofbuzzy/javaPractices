package streams;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class JsonExample {
    static void main() throws IOException {
        writeJSON();
        // readJSON();

    }

    static void writeJSON() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        Task[] task = new Task[] {
                new Task("me", "surname1")
        };
        mapper.writeValue(
                new File("flower.json"),
                task
        );
    }

    static void readJSON() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        IO.println(mapper.readValue(
                new File("flower.json"),
                new TypeReference<Task>(){}
        ));
    }
}
