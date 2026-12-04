package streams;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class StringStreams {
    static void main() {
//        IO.println(File.separatorChar);
//        new File("");
        writeIntToBinaryFile(6767);
        readBinaryToInt();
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
