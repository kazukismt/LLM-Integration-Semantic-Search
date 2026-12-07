package hw3;

import java.util.Scanner;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.stereotype.Component;

@Component 
public class EmbeddingDemo {
    private final OpenAiEmbeddingModel model;
    
    public EmbeddingDemo(OpenAiEmbeddingModel model) {
        this.model = model;
    }

    public void run(Scanner scanner) {
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        float[] vector = model.embed(text);

        System.out.println("\nEmbeddingModel result: ");
        System.out.println(vector.length);

        for (int i = 0; i < Math.min(10, vector.length); i++) {
            System.out.println("[" + i + "] " + vector[i]);
        }
    }

}