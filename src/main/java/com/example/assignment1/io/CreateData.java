package com.example.assignment1.io;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
        import java.util.List;

public class CreateData {

    private static final Path DATA_DIR = Paths.get("data");

    public static void main(String[] args) throws IOException {
        if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);

        // Master file sample (Fig.1)
        List<String> master = List.of(
                "100 Alan Jones 348.17",
                "300 Mary Smith 27.19",
                "500 Sam Sharp 0.00",
                "700 Suzy Green -14.22"
        );
        Files.write(DATA_DIR.resolve("oldmast.txt"), master);

        // Transaction sample (Fig.2)
        List<String> trans = List.of(
                "100 27.14",
                "300 62.11",
                "400 100.56",
                "900 82.17"
        );
        Files.write(DATA_DIR.resolve("trans.txt"), trans);

        System.out.println("Created data/oldmast.txt and data/trans.txt");
    }
}
