package streams;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.FileUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class CsvExample {
    static void main() throws IOException {
        String[] HEADERS = {"author", "title"};
        Reader in = new FileReader("books.csv");

        CSVFormat csvformsat = CSVFormat.DEFAULT.builder()
                .setHeader(HEADERS)
                .setSkipHeaderRecord(true)
                .build();

        Iterable<CSVRecord> records = csvformsat.parse(in);

        for (CSVRecord record : records) {
            IO.println(record.get("name"));
        }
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
