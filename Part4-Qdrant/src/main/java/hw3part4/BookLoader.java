package hw3part4;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BookLoader {

    public static List<String> loadBook(String filePath) throws IOException {

        // Read the eBook
        String text = Files.readString(
                Path.of(filePath),
                StandardCharsets.UTF_8
        );

        // Remove Gutenberg header
        int start = text.indexOf("---START OF THE PROJECT GUTENBERG EBOOK---");
        if (start >= 0) {
            int lineEnd = text.indexOf('\n', start);
            if (lineEnd >= 0) {
                text = text.substring(lineEnd + 1);
            }
        }

        // Remove Gutenberg footer
        int end = text.indexOf("---END OF THE PROJECT GUTENBERG EBOOK---");
        if (end >= 0) {
            text = text.substring(0, end);
        }

        // Normalize whitespace
        text = text.replaceAll("\\s+", " ").trim();

        // Split the book into chunks
        List<String> chunks = new ArrayList<>();

        int chunkSize = 1000;
        int overlap = 100;

        for (int i = 0; i < text.length(); i += chunkSize - overlap) {

            int endIndex = Math.min(i + chunkSize, text.length());

            String chunk = text.substring(i, endIndex);

            if (!chunk.isBlank()) {
                chunks.add(chunk);
            }

            if (endIndex == text.length()) {
                break;
            }
        }

        return chunks;
    }
}
