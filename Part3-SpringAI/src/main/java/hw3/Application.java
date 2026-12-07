package hw3;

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
    CommandLineRunner menu(
            ChatDemo chat,
            DocumentEmbeddingDemo documentEmbedding,
            EmbeddingDemo embedding,
            ImageDemo image,
            ModerationDemo moderation,
            SpeechDemo speech) {

        return args -> {
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n--- HW3 PART 3 ---");
                System.out.println("1. ChatModel");
                System.out.println("2. DocumentEmbeddingModel");
                System.out.println("3. EmbeddingModel");
                System.out.println("4. ImageModel");
                System.out.println("5. ModerationModel");
                System.out.println("6. SpeechModel");
                System.out.println("7. Exit");
                System.out.print("Select a model: ");

                String choice = scanner.nextLine();

                try {
                    switch (choice) {
                        case "1" -> chat.run(scanner);
                        case "2" -> documentEmbedding.run();
                        case "3" -> embedding.run(scanner);
                        case "4" -> image.run(scanner);
                        case "5" -> moderation.run(scanner);
                        case "6" -> speech.run(scanner);
                        case "7" -> {
                            System.out.println("END");
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        };
    }
}