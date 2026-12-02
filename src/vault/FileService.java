package vault;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileService {

    public byte[] read(Path path) throws IOException {
        return Files.readAllBytes(path);
    }

    public void write(Path path, byte[] data) throws IOException {
        Files.write(path, data);
    }

    public List<Path> listVaults(Path dir) throws IOException {
        try (Stream<Path> stream = Files.list(dir)) {
            return stream
                .filter(p -> p.getFileName().toString().endsWith(".vault"))
                .collect(Collectors.toList());
        }
    }

    public byte[] readHeader(Path path, int headerSize) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "r")) {
            byte[] header = new byte[headerSize];
            raf.readFully(header);
            return header;
        }
    }
}