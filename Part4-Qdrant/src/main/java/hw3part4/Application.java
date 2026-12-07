package hw3part4;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner run(QdrantService qdrantService) {

        return args -> {

            Scanner scanner = new Scanner(System.in);

            System.out.println("---HW3 PART 4: QDRANT VECTOR SEARCH---");

            // Import book only if the collection is empty
            if (!qdrantService.hasBookData()) {

                System.out.println("No book data found.");
                System.out.println("Loading eBook...");

                List<String> chunks =
                        BookLoader.loadBook("books/book1.txt");

                System.out.println("Total chunks: " + chunks.size());
                System.out.println("Generating embeddings and saving to Qdrant");

                qdrantService.saveBook(
                        chunks,
                        "Voyages and travels of Marco Polo"
                );

            } else {

                System.out.println("Book already exists in Qdrant.");
                System.out.println("Skipping insertion.");

            }

            // Search loop
            while (true) {

                System.out.print("\nEnter search text (exit to quit): ");

                String query = scanner.nextLine().trim();

                if (query.equalsIgnoreCase("exit")) {
                    System.out.println("Goodbye!");
                    break;
                }

                if (query.isEmpty()) {
                    System.out.println("Please enter a search string.");
                    continue;
                }

                qdrantService.search(query);
            }

            scanner.close();
        };
    }
}
