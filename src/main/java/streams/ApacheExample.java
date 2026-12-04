package streams;

import org.apache.commons.io.FileUtils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ApacheExample {
    static void main() throws IOException {
        List<String> lines = FileUtils.readLines(new File("flower.txt"));
        IO.println(lines);
    }

    static void writeIntToBinaryFile(int num) {
        try (
            BufferedWriter writer = Files.newBufferedWriter(
                    Path.of("flower.txt"),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            )){
            writer.write(Integer.toString(num));

        } catch (RuntimeException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void readBinaryToInt() {
        try (
                BufferedReader reader = Files.newBufferedReader(
                        Path.of("flower.txt"),
                        StandardCharsets.UTF_8
                )){
            IO.println(reader.readLine());

        } catch (RuntimeException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
